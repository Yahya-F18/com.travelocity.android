package com.expedia.p125lx.infosite.view;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.InterfaceC4106k0;
import androidx.view.InterfaceC4149x;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.android.design.extensions.ContextExtensionsKt;
import com.expedia.bookings.androidcommon.banner.UDSBannerWidgetViewModel;
import com.expedia.bookings.androidcommon.banner.UDSBannerWidgetWithChromeTabsSupport;
import com.expedia.bookings.androidcommon.bitmaps.IMedia;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.recycler.RecyclerGallery;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.bookings.androidcommon.utils.chromestab.ChromeTabsHelper;
import com.expedia.bookings.data.p075lx.LXInfositeParams;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.extensions.LocalDateGraphQLExtensionKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.ViewInflaterProvider;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.common.LXNavigator;
import com.expedia.p125lx.common.LXUtils;
import com.expedia.p125lx.infosite.activityinfo.view.LXActivityInfoWidget;
import com.expedia.p125lx.infosite.amenity.view.LXAmenityWidget;
import com.expedia.p125lx.infosite.cleanliness.LXCleanlinessSummaryWidget;
import com.expedia.p125lx.infosite.data.LXInfositeParcelableParams;
import com.expedia.p125lx.infosite.date.interfaces.LXSelectedDateListener;
import com.expedia.p125lx.infosite.date.view.LXDateRangeWidget;
import com.expedia.p125lx.infosite.discount.LXDiscountWidget;
import com.expedia.p125lx.infosite.expandableinfo.LXExpandableInfoWidget;
import com.expedia.p125lx.infosite.map.view.LXMapContainer;
import com.expedia.p125lx.infosite.offer.OffersComponentRecyclerViewAdapter;
import com.expedia.p125lx.infosite.price.view.LXPriceWidget;
import com.expedia.p125lx.infosite.reviews.widget.LXReviewWidget;
import com.expedia.p125lx.infosite.view.LXInfositeContentWidget;
import com.expedia.p125lx.infosite.view.LXInfositeContentWidget$viewModel$2$14;
import com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.android.p064ui.components.skeleton.EGDSSkeleton;
import du3.C23268a;
import hz2.C33416e;
import java.util.List;
import jh1.EnumC36643j;
import jh1.LXBadgeRating;
import jh1.LXCarouselDataHelper;
import jz1.C38502x;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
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
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KFunction;
import kotlin.reflect.KProperty;
import ma.AbstractC46506w0;
import md0.ActivitiySearchCriteriaInput;
import md0.ActivityDateRangeInput;
import md0.ActivityDestinationInput;
import md0.ActivitySearchCriteriaDateRangeInput;
import md0.DateInput;
import md0.PrimaryActivitySearchCriteriaInput;
import md0.jc3;
import mj2.C52337m;
import mj2.OneKeyBurnSwitchAction;
import mj2.OneKeyMessagingCardAction;
import nj2.C55303r;
import oh1.C57498f;
import oh1.C57500h;
import oi1.C57528b;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;
import p604sw.AndroidOneKeyLoyaltyMessagingCardQuery;
import p658v0.C76975c;
import p813zj.DirectFeedbackCallToAction;
import ph1.AbstractC60047a;
import s72.UISPrimePageIdentity;
import sb3.EnumC68178c;
import sk.AndroidActivityDetailsActivityInfoQuery;
import uh1.C75635f;
import uz2.AbstractC76863d;
import vh1.C77779b;
import vi1.C77827b;
import vt3.C78331a;
import vt3.C78332b;
import ws3.AbstractC80849q;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88517g;

/* compiled from: LXInfositeContentWidget.kt */
@Metadata(m122959d1 = {"\u0000ª\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0011J\u000f\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0011J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u001d\u0010 \u001a\u00020\r2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\rH\u0002¢\u0006\u0004\b\"\u0010\u0011J\u000f\u0010#\u001a\u00020\rH\u0002¢\u0006\u0004\b#\u0010\u0011J\u000f\u0010$\u001a\u00020\rH\u0002¢\u0006\u0004\b$\u0010\u0011J\u000f\u0010%\u001a\u00020\rH\u0002¢\u0006\u0004\b%\u0010\u0011J\u000f\u0010&\u001a\u00020\rH\u0002¢\u0006\u0004\b&\u0010\u0011J\u000f\u0010'\u001a\u00020\rH\u0002¢\u0006\u0004\b'\u0010\u0011J\u000f\u0010(\u001a\u00020\rH\u0002¢\u0006\u0004\b(\u0010\u0011J\u000f\u0010)\u001a\u00020\rH\u0002¢\u0006\u0004\b)\u0010\u0011J\u000f\u0010*\u001a\u00020\rH\u0002¢\u0006\u0004\b*\u0010\u0011J\u0017\u0010,\u001a\u00020\r2\u0006\u0010+\u001a\u00020\u000bH\u0002¢\u0006\u0004\b,\u0010\u000fJ\u0017\u0010-\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b-\u0010\u000fJ\u0019\u00101\u001a\u0002002\b\u0010/\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b1\u00102J\u001f\u00105\u001a\u00020\r2\u0006\u00104\u001a\u0002032\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\rH\u0007¢\u0006\u0004\b7\u0010\u0011J\u0019\u0010<\u001a\u00020\r2\b\u00109\u001a\u0004\u0018\u000108H\u0001¢\u0006\u0004\b:\u0010;J!\u0010@\u001a\u00020\r2\u0006\u0010=\u001a\u00020\u00182\b\u0010?\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\r2\u0006\u0010=\u001a\u00020\u0018H\u0016¢\u0006\u0004\bB\u0010\u001bJ\u0017\u0010C\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\bC\u0010\u001bJ\r\u0010D\u001a\u00020\r¢\u0006\u0004\bD\u0010\u0011J\r\u0010E\u001a\u00020\r¢\u0006\u0004\bE\u0010\u0011R\u001b\u0010K\u001a\u00020F8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u001b\u0010P\u001a\u00020L8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bM\u0010H\u001a\u0004\bN\u0010OR\u001b\u0010U\u001a\u00020Q8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bR\u0010H\u001a\u0004\bS\u0010TR\u001b\u0010Z\u001a\u00020V8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bW\u0010H\u001a\u0004\bX\u0010YR!\u0010`\u001a\u00020[8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\\\u0010H\u0012\u0004\b_\u0010\u0011\u001a\u0004\b]\u0010^R\u001b\u0010e\u001a\u00020a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bb\u0010H\u001a\u0004\bc\u0010dR\u001b\u0010j\u001a\u00020f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bg\u0010H\u001a\u0004\bh\u0010iR\u001b\u0010m\u001a\u00020f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bk\u0010H\u001a\u0004\bl\u0010iR\u001b\u0010r\u001a\u00020n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bo\u0010H\u001a\u0004\bp\u0010qR\u001b\u0010u\u001a\u00020n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bs\u0010H\u001a\u0004\bt\u0010qR\u001b\u0010x\u001a\u00020n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bv\u0010H\u001a\u0004\bw\u0010qR\u001b\u0010{\u001a\u00020n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\by\u0010H\u001a\u0004\bz\u0010qR\u001b\u0010~\u001a\u00020n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b|\u0010H\u001a\u0004\b}\u0010qR\u001d\u0010\u0081\u0001\u001a\u00020n8FX\u0086\u0084\u0002¢\u0006\r\n\u0004\b\u007f\u0010H\u001a\u0005\b\u0080\u0001\u0010qR\u001e\u0010\u0084\u0001\u001a\u00020n8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0082\u0001\u0010H\u001a\u0005\b\u0083\u0001\u0010qR\u001e\u0010\u0087\u0001\u001a\u00020n8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0085\u0001\u0010H\u001a\u0005\b\u0086\u0001\u0010qR\u001e\u0010\u008a\u0001\u001a\u00020n8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0088\u0001\u0010H\u001a\u0005\b\u0089\u0001\u0010qR \u0010\u008f\u0001\u001a\u00030\u008b\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u008c\u0001\u0010H\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001R \u0010\u0094\u0001\u001a\u00030\u0090\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0091\u0001\u0010H\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001e\u0010\u0097\u0001\u001a\u00020f8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0095\u0001\u0010H\u001a\u0005\b\u0096\u0001\u0010iR\u001e\u0010\u009a\u0001\u001a\u00020f8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0098\u0001\u0010H\u001a\u0005\b\u0099\u0001\u0010iR\u001e\u0010\u009d\u0001\u001a\u00020f8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u009b\u0001\u0010H\u001a\u0005\b\u009c\u0001\u0010iR \u0010¢\u0001\u001a\u00030\u009e\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u009f\u0001\u0010H\u001a\u0006\b \u0001\u0010¡\u0001R\u001e\u0010¥\u0001\u001a\u00020f8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b£\u0001\u0010H\u001a\u0005\b¤\u0001\u0010iR\u001e\u0010¨\u0001\u001a\u00020f8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b¦\u0001\u0010H\u001a\u0005\b§\u0001\u0010iR\u001e\u0010«\u0001\u001a\u00020f8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b©\u0001\u0010H\u001a\u0005\bª\u0001\u0010iR,\u0010\u00ad\u0001\u001a\u0005\u0018\u00010¬\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001\"\u0006\b±\u0001\u0010²\u0001R*\u0010´\u0001\u001a\u00030³\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R*\u0010»\u0001\u001a\u00030º\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b»\u0001\u0010¼\u0001\u001a\u0006\b½\u0001\u0010¾\u0001\"\u0006\b¿\u0001\u0010À\u0001R*\u0010Á\u0001\u001a\u00030º\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\bÁ\u0001\u0010¼\u0001\u001a\u0006\bÂ\u0001\u0010¾\u0001\"\u0006\bÃ\u0001\u0010À\u0001R*\u0010Ä\u0001\u001a\u00030º\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\bÄ\u0001\u0010¼\u0001\u001a\u0006\bÅ\u0001\u0010¾\u0001\"\u0006\bÆ\u0001\u0010À\u0001R\u001c\u0010È\u0001\u001a\u0005\u0018\u00010Ç\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010É\u0001R!\u0010Ï\u0001\u001a\u00030Ê\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bË\u0001\u0010Ì\u0001\u001a\u0006\bÍ\u0001\u0010Î\u0001R\u001d\u0010Ñ\u0001\u001a\u00030Ð\u00018\u0006¢\u0006\u0010\n\u0006\bÑ\u0001\u0010Ò\u0001\u001a\u0006\bÓ\u0001\u0010Ô\u0001R\u0018\u0010Ö\u0001\u001a\u00030Õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R*\u0010Ù\u0001\u001a\u00030Ø\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÙ\u0001\u0010Ú\u0001\u001a\u0006\bÛ\u0001\u0010Ü\u0001\"\u0006\bÝ\u0001\u0010Þ\u0001R*\u0010à\u0001\u001a\u00030ß\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bà\u0001\u0010á\u0001\u001a\u0006\bâ\u0001\u0010ã\u0001\"\u0006\bä\u0001\u0010å\u0001R*\u0010ç\u0001\u001a\u00030æ\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bç\u0001\u0010è\u0001\u001a\u0006\bé\u0001\u0010ê\u0001\"\u0006\bë\u0001\u0010ì\u0001R5\u0010õ\u0001\u001a\u00030í\u00012\b\u0010î\u0001\u001a\u00030í\u00018F@FX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\bï\u0001\u0010ð\u0001\u001a\u0006\bñ\u0001\u0010ò\u0001\"\u0006\bó\u0001\u0010ô\u0001¨\u0006ø\u0001²\u0006\u0010\u0010÷\u0001\u001a\u00030ö\u00018\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/lx/infosite/view/LXInfositeContentWidget;", "Landroidx/core/widget/NestedScrollView;", "Lcom/expedia/bookings/androidcommon/recycler/RecyclerGallery$GalleryItemListener;", "Lcom/expedia/bookings/androidcommon/recycler/RecyclerGallery$IImageViewBitmapLoadedListener;", "Lcom/expedia/bookings/androidcommon/recycler/RecyclerGallery$GalleryItemScrollListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/expedia/bookings/data/lx/LXInfositeParams;", "lxInfositeParams", "", "showCarousalView", "(Lcom/expedia/bookings/data/lx/LXInfositeParams;)V", "launchTrips", "()V", "Lsk/i$m;", "directFeedbackCallToAction", "showDirectFeedbackLink", "(Lsk/i$m;)V", "showOneKeyMessagingCard", "showOneKeyBanner", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "updateGalleryChildrenHeights", "(I)V", "resizeImageViews", "", "Lcom/expedia/bookings/androidcommon/bitmaps/IMedia;", "mediaList", "prepareGallery", "(Ljava/util/List;)V", "prepareAmenityWidget", "prepareMapWidget", "prepareCleanlinessSummaryWidget", "showAboutActivitySection", "showHighlightsSection", "showInclusionsWidget", "showExclusionsWidget", "showKnowBeforeBookWidget", "prepareDateRangeWidget", "infositeParams", "showSharedUIOffersComponent", "showReviewOverviewComponent", "Lmd0/d1;", "activityDateRange", "Lmd0/v;", "createSearchCriteria", "(Lmd0/d1;)Lmd0/v;", "Lph1/a;", "compactCardInteraction", "interactionCall", "(Lph1/a;Lcom/expedia/bookings/data/lx/LXInfositeParams;)V", "showLoader", "", "link", "startActivityByDeepLink$lx_release", "(Ljava/lang/String;)V", "startActivityByDeepLink", "position", "", "item", "onGalleryItemClicked", "(ILjava/lang/Object;)V", "onGalleryItemScrolled", "onImageViewBitmapLoaded", "isDateRangeWidgetInitialized", "cleanUp", "Lcom/expedia/bookings/androidcommon/banner/UDSBannerWidgetWithChromeTabsSupport;", "headerBanner$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getHeaderBanner", "()Lcom/expedia/bookings/androidcommon/banner/UDSBannerWidgetWithChromeTabsSupport;", "headerBanner", "Landroid/widget/LinearLayout;", "infositeGalleryContainer$delegate", "getInfositeGalleryContainer", "()Landroid/widget/LinearLayout;", "infositeGalleryContainer", "Lcom/expedia/bookings/androidcommon/recycler/RecyclerGallery;", "infositeGallery$delegate", "getInfositeGallery", "()Lcom/expedia/bookings/androidcommon/recycler/RecyclerGallery;", "infositeGallery", "Lcom/expedia/lx/infosite/discount/LXDiscountWidget;", "discountWidget$delegate", "getDiscountWidget", "()Lcom/expedia/lx/infosite/discount/LXDiscountWidget;", "discountWidget", "Lcom/expedia/lx/infosite/price/view/LXPriceWidget;", "priceWidget$delegate", "getPriceWidget", "()Lcom/expedia/lx/infosite/price/view/LXPriceWidget;", "getPriceWidget$annotations", "priceWidget", "Lcom/expedia/lx/infosite/reviews/widget/LXReviewWidget;", "reviewWidget$delegate", "getReviewWidget", "()Lcom/expedia/lx/infosite/reviews/widget/LXReviewWidget;", "reviewWidget", "Landroidx/compose/ui/platform/ComposeView;", "highlightedReviewView$delegate", "getHighlightedReviewView", "()Landroidx/compose/ui/platform/ComposeView;", "highlightedReviewView", "reviewComposeWidget$delegate", "getReviewComposeWidget", "reviewComposeWidget", "Landroid/view/ViewStub;", "amenityWidgetViewStub$delegate", "getAmenityWidgetViewStub", "()Landroid/view/ViewStub;", "amenityWidgetViewStub", "aboutActivityWidgetViewStub$delegate", "getAboutActivityWidgetViewStub", "aboutActivityWidgetViewStub", "highlightsWidgetViewStub$delegate", "getHighlightsWidgetViewStub", "highlightsWidgetViewStub", "mapWidgetViewStub$delegate", "getMapWidgetViewStub", "mapWidgetViewStub", "cleanlinessSummaryViewStub$delegate", "getCleanlinessSummaryViewStub", "cleanlinessSummaryViewStub", "inclusionsViewStub$delegate", "getInclusionsViewStub", "inclusionsViewStub", "exclusionsViewStub$delegate", "getExclusionsViewStub", "exclusionsViewStub", "knowBeforeBookViewStub$delegate", "getKnowBeforeBookViewStub", "knowBeforeBookViewStub", "dateRangeWidgetViewStub$delegate", "getDateRangeWidgetViewStub", "dateRangeWidgetViewStub", "Landroidx/recyclerview/widget/RecyclerView;", "offersComponentRecyclerView$delegate", "getOffersComponentRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "offersComponentRecyclerView", "Landroid/widget/TextView;", "offersComponentErrorView$delegate", "getOffersComponentErrorView", "()Landroid/widget/TextView;", "offersComponentErrorView", "oneKeyMessagingCard$delegate", "getOneKeyMessagingCard", "oneKeyMessagingCard", "directFeedbackLink$delegate", "getDirectFeedbackLink", "directFeedbackLink", "oneKeyBanner$delegate", "getOneKeyBanner", "oneKeyBanner", "Lcom/eg/android/ui/components/skeleton/EGDSSkeleton;", "offerComponentLoadingView$delegate", "getOfferComponentLoadingView", "()Lcom/eg/android/ui/components/skeleton/EGDSSkeleton;", "offerComponentLoadingView", "recommendationCarousalComposeWidget$delegate", "getRecommendationCarousalComposeWidget", "recommendationCarousalComposeWidget", "faqComposeWidget$delegate", "getFaqComposeWidget", "faqComposeWidget", "searchLoader$delegate", "getSearchLoader", "searchLoader", "Lcom/expedia/bookings/androidcommon/utils/chromestab/ChromeTabsHelper;", "chromeTabsHelper", "Lcom/expedia/bookings/androidcommon/utils/chromestab/ChromeTabsHelper;", "getChromeTabsHelper", "()Lcom/expedia/bookings/androidcommon/utils/chromestab/ChromeTabsHelper;", "setChromeTabsHelper", "(Lcom/expedia/bookings/androidcommon/utils/chromestab/ChromeTabsHelper;)V", "Lcom/expedia/lx/infosite/date/view/LXDateRangeWidget;", "dateRangeWidget", "Lcom/expedia/lx/infosite/date/view/LXDateRangeWidget;", "getDateRangeWidget", "()Lcom/expedia/lx/infosite/date/view/LXDateRangeWidget;", "setDateRangeWidget", "(Lcom/expedia/lx/infosite/date/view/LXDateRangeWidget;)V", "Lcom/expedia/lx/infosite/expandableinfo/LXExpandableInfoWidget;", "inclusionsWidget", "Lcom/expedia/lx/infosite/expandableinfo/LXExpandableInfoWidget;", "getInclusionsWidget", "()Lcom/expedia/lx/infosite/expandableinfo/LXExpandableInfoWidget;", "setInclusionsWidget", "(Lcom/expedia/lx/infosite/expandableinfo/LXExpandableInfoWidget;)V", "exclusionsWidget", "getExclusionsWidget", "setExclusionsWidget", "knowBeforeBookWidget", "getKnowBeforeBookWidget", "setKnowBeforeBookWidget", "Lcom/expedia/lx/infosite/cleanliness/LXCleanlinessSummaryWidget;", "cleanlinessSummaryWidget", "Lcom/expedia/lx/infosite/cleanliness/LXCleanlinessSummaryWidget;", "Lcom/expedia/lx/infosite/offer/OffersComponentRecyclerViewAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "getAdapter", "()Lcom/expedia/lx/infosite/offer/OffersComponentRecyclerViewAdapter;", "adapter", "Lxs3/b;", "disposable", "Lxs3/b;", "getDisposable", "()Lxs3/b;", "Lxv3/o0;", "uiScope", "Lxv3/o0;", "Loh1/h;", "lxCarouselViewModelFactory", "Loh1/h;", "getLxCarouselViewModelFactory", "()Loh1/h;", "setLxCarouselViewModelFactory", "(Loh1/h;)V", "Lvi1/b;", "lxReviewsViewModelFactory", "Lvi1/b;", "getLxReviewsViewModelFactory", "()Lvi1/b;", "setLxReviewsViewModelFactory", "(Lvi1/b;)V", "Lvh1/b;", "lxFaqViewModelFactory", "Lvh1/b;", "getLxFaqViewModelFactory", "()Lvh1/b;", "setLxFaqViewModelFactory", "(Lvh1/b;)V", "Lcom/expedia/lx/infosite/viewmodel/LXInfositeContentWidgetViewModel;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/lx/infosite/viewmodel/LXInfositeContentWidgetViewModel;", "setViewModel", "(Lcom/expedia/lx/infosite/viewmodel/LXInfositeContentWidgetViewModel;)V", "viewModel", "", "showReviewComponent", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LXInfositeContentWidget extends Hilt_LXInfositeContentWidget implements RecyclerGallery.GalleryItemListener, RecyclerGallery.IImageViewBitmapLoadedListener, RecyclerGallery.GalleryItemScrollListener {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(LXInfositeContentWidget.class, "headerBanner", "getHeaderBanner()Lcom/expedia/bookings/androidcommon/banner/UDSBannerWidgetWithChromeTabsSupport;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositeContentWidget.class, "infositeGalleryContainer", "getInfositeGalleryContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositeContentWidget.class, "infositeGallery", "getInfositeGallery()Lcom/expedia/bookings/androidcommon/recycler/RecyclerGallery;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositeContentWidget.class, "discountWidget", "getDiscountWidget()Lcom/expedia/lx/infosite/discount/LXDiscountWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositeContentWidget.class, "priceWidget", "getPriceWidget()Lcom/expedia/lx/infosite/price/view/LXPriceWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositeContentWidget.class, "reviewWidget", "getReviewWidget()Lcom/expedia/lx/infosite/reviews/widget/LXReviewWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositeContentWidget.class, "highlightedReviewView", "getHighlightedReviewView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositeContentWidget.class, "reviewComposeWidget", "getReviewComposeWidget()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositeContentWidget.class, "amenityWidgetViewStub", "getAmenityWidgetViewStub()Landroid/view/ViewStub;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositeContentWidget.class, "aboutActivityWidgetViewStub", "getAboutActivityWidgetViewStub()Landroid/view/ViewStub;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositeContentWidget.class, "highlightsWidgetViewStub", "getHighlightsWidgetViewStub()Landroid/view/ViewStub;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositeContentWidget.class, "mapWidgetViewStub", "getMapWidgetViewStub()Landroid/view/ViewStub;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositeContentWidget.class, "cleanlinessSummaryViewStub", "getCleanlinessSummaryViewStub()Landroid/view/ViewStub;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositeContentWidget.class, "inclusionsViewStub", "getInclusionsViewStub()Landroid/view/ViewStub;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositeContentWidget.class, "exclusionsViewStub", "getExclusionsViewStub()Landroid/view/ViewStub;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositeContentWidget.class, "knowBeforeBookViewStub", "getKnowBeforeBookViewStub()Landroid/view/ViewStub;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositeContentWidget.class, "dateRangeWidgetViewStub", "getDateRangeWidgetViewStub()Landroid/view/ViewStub;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositeContentWidget.class, "offersComponentRecyclerView", "getOffersComponentRecyclerView()Landroidx/recyclerview/widget/RecyclerView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositeContentWidget.class, "offersComponentErrorView", "getOffersComponentErrorView()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositeContentWidget.class, "oneKeyMessagingCard", "getOneKeyMessagingCard()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositeContentWidget.class, "directFeedbackLink", "getDirectFeedbackLink()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositeContentWidget.class, "oneKeyBanner", "getOneKeyBanner()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositeContentWidget.class, "offerComponentLoadingView", "getOfferComponentLoadingView()Lcom/eg/android/ui/components/skeleton/EGDSSkeleton;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositeContentWidget.class, "recommendationCarousalComposeWidget", "getRecommendationCarousalComposeWidget()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositeContentWidget.class, "faqComposeWidget", "getFaqComposeWidget()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositeContentWidget.class, "searchLoader", "getSearchLoader()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(LXInfositeContentWidget.class, "viewModel", "getViewModel()Lcom/expedia/lx/infosite/viewmodel/LXInfositeContentWidgetViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: aboutActivityWidgetViewStub$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty aboutActivityWidgetViewStub;

    /* renamed from: adapter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy adapter;

    /* renamed from: amenityWidgetViewStub$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty amenityWidgetViewStub;
    private ChromeTabsHelper chromeTabsHelper;

    /* renamed from: cleanlinessSummaryViewStub$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty cleanlinessSummaryViewStub;
    private LXCleanlinessSummaryWidget cleanlinessSummaryWidget;
    public LXDateRangeWidget dateRangeWidget;

    /* renamed from: dateRangeWidgetViewStub$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty dateRangeWidgetViewStub;

    /* renamed from: directFeedbackLink$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty directFeedbackLink;

    /* renamed from: discountWidget$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty discountWidget;

    @NotNull
    private final C83961b disposable;

    /* renamed from: exclusionsViewStub$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty exclusionsViewStub;
    public LXExpandableInfoWidget exclusionsWidget;

    /* renamed from: faqComposeWidget$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty faqComposeWidget;

    /* renamed from: headerBanner$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty headerBanner;

    /* renamed from: highlightedReviewView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty highlightedReviewView;

    /* renamed from: highlightsWidgetViewStub$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty highlightsWidgetViewStub;

    /* renamed from: inclusionsViewStub$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty inclusionsViewStub;
    public LXExpandableInfoWidget inclusionsWidget;

    /* renamed from: infositeGallery$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty infositeGallery;

    /* renamed from: infositeGalleryContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty infositeGalleryContainer;

    /* renamed from: knowBeforeBookViewStub$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty knowBeforeBookViewStub;
    public LXExpandableInfoWidget knowBeforeBookWidget;
    public C57500h lxCarouselViewModelFactory;
    public C77779b lxFaqViewModelFactory;
    public C77827b lxReviewsViewModelFactory;

    /* renamed from: mapWidgetViewStub$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty mapWidgetViewStub;

    /* renamed from: offerComponentLoadingView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty offerComponentLoadingView;

    /* renamed from: offersComponentErrorView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty offersComponentErrorView;

    /* renamed from: offersComponentRecyclerView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty offersComponentRecyclerView;

    /* renamed from: oneKeyBanner$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty oneKeyBanner;

    /* renamed from: oneKeyMessagingCard$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty oneKeyMessagingCard;

    /* renamed from: priceWidget$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty priceWidget;

    /* renamed from: recommendationCarousalComposeWidget$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty recommendationCarousalComposeWidget;

    /* renamed from: reviewComposeWidget$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty reviewComposeWidget;

    /* renamed from: reviewWidget$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty reviewWidget;

    /* renamed from: searchLoader$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty searchLoader;

    @NotNull
    private final InterfaceC84103o0 uiScope;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* compiled from: LXInfositeContentWidget.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.lx.infosite.view.LXInfositeContentWidget$showOneKeyBanner$1", m123675f = "LXInfositeContentWidget.kt", m123676l = {457}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.lx.infosite.view.LXInfositeContentWidget$showOneKeyBanner$1 */
    public static final class C161221 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C161221(Continuation<? super C161221> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LXInfositeContentWidget.this.new C161221(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> oneKeyBannerState = LXInfositeContentWidget.this.getViewModel().getOneKeyBannerState();
                final LXInfositeContentWidget lXInfositeContentWidget = LXInfositeContentWidget.this;
                InterfaceC5606j<? super AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget.showOneKeyBanner.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                        ViewExtensionsKt.setVisibility(lXInfositeContentWidget.getOneKeyBanner(), !(abstractC76863d instanceof AbstractC76863d.Error));
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (oneKeyBannerState.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C161221) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LXInfositeContentWidget.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.lx.infosite.view.LXInfositeContentWidget$showOneKeyMessagingCard$1", m123675f = "LXInfositeContentWidget.kt", m123676l = {417}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.lx.infosite.view.LXInfositeContentWidget$showOneKeyMessagingCard$1 */
    public static final class C161241 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C161241(Continuation<? super C161241> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LXInfositeContentWidget.this.new C161241(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<AbstractC76863d<AndroidOneKeyLoyaltyMessagingCardQuery.Data>> oneKeyMessagingCardState = LXInfositeContentWidget.this.getViewModel().getOneKeyMessagingCardState();
                final LXInfositeContentWidget lXInfositeContentWidget = LXInfositeContentWidget.this;
                InterfaceC5606j<? super AbstractC76863d<AndroidOneKeyLoyaltyMessagingCardQuery.Data>> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget.showOneKeyMessagingCard.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((AbstractC76863d<AndroidOneKeyLoyaltyMessagingCardQuery.Data>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(AbstractC76863d<AndroidOneKeyLoyaltyMessagingCardQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                        ViewExtensionsKt.setVisibility(lXInfositeContentWidget.getOneKeyMessagingCard(), !(abstractC76863d instanceof AbstractC76863d.Error));
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (oneKeyMessagingCardState.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C161241) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LXInfositeContentWidget(@NotNull final Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.headerBanner = KotterKnifeKt.bindView(this, C16007R.id.detail_travel_advisory);
        this.infositeGalleryContainer = KotterKnifeKt.bindView(this, C16007R.id.infosite_gallery_container);
        this.infositeGallery = KotterKnifeKt.bindView(this, C16007R.id.activity_gallery);
        this.discountWidget = KotterKnifeKt.bindView(this, C16007R.id.infosite_discount_widget);
        this.priceWidget = KotterKnifeKt.bindView(this, C16007R.id.infosite_price_widget);
        this.reviewWidget = KotterKnifeKt.bindView(this, C16007R.id.infosite_review_widget);
        this.highlightedReviewView = KotterKnifeKt.bindView(this, C16007R.id.highlighted_review_view);
        this.reviewComposeWidget = KotterKnifeKt.bindView(this, C16007R.id.infosite_review_widget_compose);
        this.amenityWidgetViewStub = KotterKnifeKt.bindView(this, C16007R.id.amenity_widget_view_stub);
        this.aboutActivityWidgetViewStub = KotterKnifeKt.bindView(this, C16007R.id.about_activity_widget_view_stub);
        this.highlightsWidgetViewStub = KotterKnifeKt.bindView(this, C16007R.id.highlights_widget_view_stub);
        this.mapWidgetViewStub = KotterKnifeKt.bindView(this, C16007R.id.map_widget_view_stub);
        this.cleanlinessSummaryViewStub = KotterKnifeKt.bindView(this, C16007R.id.cleanliness_summary_view_stub);
        this.inclusionsViewStub = KotterKnifeKt.bindView(this, C16007R.id.inclusions_view_stub);
        this.exclusionsViewStub = KotterKnifeKt.bindView(this, C16007R.id.exclusions_view_stub);
        this.knowBeforeBookViewStub = KotterKnifeKt.bindView(this, C16007R.id.know_before_book_view_stub);
        this.dateRangeWidgetViewStub = KotterKnifeKt.bindView(this, C16007R.id.date_range_widget_view_stub);
        this.offersComponentRecyclerView = KotterKnifeKt.bindView(this, C16007R.id.lx_infosite_offers_component_recycler_view);
        this.offersComponentErrorView = KotterKnifeKt.bindView(this, C16007R.id.lx_infosite_offers_component_error_view);
        this.oneKeyMessagingCard = KotterKnifeKt.bindView(this, C16007R.id.one_key_banner);
        this.directFeedbackLink = KotterKnifeKt.bindView(this, C16007R.id.direct_feedback_link_component);
        this.oneKeyBanner = KotterKnifeKt.bindView(this, C16007R.id.one_key_component);
        this.offerComponentLoadingView = KotterKnifeKt.bindView(this, C16007R.id.lx_infosite_offers_component_loader_view);
        this.recommendationCarousalComposeWidget = KotterKnifeKt.bindView(this, C16007R.id.infosite_recommendation_carousal);
        this.faqComposeWidget = KotterKnifeKt.bindView(this, C16007R.id.infosite_faq_view);
        this.searchLoader = KotterKnifeKt.bindView(this, C16007R.id.lx_infosite_progress_view);
        this.adapter = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.view.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXInfositeContentWidget.adapter_delegate$lambda$0(context);
            }
        });
        this.disposable = new C83961b();
        this.uiScope = C84107p0.m264714a(C84060e1.m264496c());
        LayoutInflater.from(context).inflate(C16007R.layout.lx_infosite_content_widget, (ViewGroup) this, true);
        setPadding(0, C10637Ui.toolbarSizeWithStatusBar(context), 0, 0);
        this.viewModel = new NotNullObservableProperty<LXInfositeContentWidgetViewModel>() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(LXInfositeContentWidgetViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final LXInfositeContentWidgetViewModel lXInfositeContentWidgetViewModel = newValue;
                this.this$0.getDiscountWidget().setViewModel(lXInfositeContentWidgetViewModel.getDiscountWidgetViewModel());
                this.this$0.getPriceWidget().setViewModel(lXInfositeContentWidgetViewModel.getPriceWidgetViewModel());
                this.this$0.getReviewWidget().setViewModel(lXInfositeContentWidgetViewModel.getReviewWidgetViewModel());
                this.this$0.getAdapter().setViewModel(lXInfositeContentWidgetViewModel.getOffersComponentRecyclerViewAdapterViewModel());
                lXInfositeContentWidgetViewModel.getLxDependencySource().getAnimationAnimatorSource().setupLoadingAnimation(this.this$0.getOfferComponentLoadingView(), true);
                this.this$0.getOfferComponentLoadingView().setVisibility(0);
                lXInfositeContentWidgetViewModel.getDisplaySizeStream().onNext(DeviceUtils.getDisplaySize(context));
                C78332b<List<IMedia>> galleryMediaStream = lXInfositeContentWidgetViewModel.getGalleryMediaStream();
                final LXInfositeContentWidget lXInfositeContentWidget = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe = galleryMediaStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(List<? extends IMedia> list) {
                        LXInfositeContentWidget lXInfositeContentWidget2 = lXInfositeContentWidget;
                        Intrinsics.m123812g(list);
                        lXInfositeContentWidget2.prepareGallery(list);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.this$0.getDisposable());
                C78332b<Unit> showAmenityWidgetStream = lXInfositeContentWidgetViewModel.getShowAmenityWidgetStream();
                final LXInfositeContentWidget lXInfositeContentWidget2 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe2 = showAmenityWidgetStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        lXInfositeContentWidget2.prepareAmenityWidget();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.this$0.getDisposable());
                C78332b<Unit> showAboutActivityStream = lXInfositeContentWidgetViewModel.getShowAboutActivityStream();
                final LXInfositeContentWidget lXInfositeContentWidget3 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe3 = showAboutActivityStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$3
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        lXInfositeContentWidget3.showAboutActivitySection();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, this.this$0.getDisposable());
                C78332b<Unit> showHighlightsStream = lXInfositeContentWidgetViewModel.getShowHighlightsStream();
                final LXInfositeContentWidget lXInfositeContentWidget4 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe4 = showHighlightsStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$4
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        lXInfositeContentWidget4.showHighlightsSection();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe4, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe4, this.this$0.getDisposable());
                C78332b<Unit> showMapWidgetStream = lXInfositeContentWidgetViewModel.getShowMapWidgetStream();
                final LXInfositeContentWidget lXInfositeContentWidget5 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe5 = showMapWidgetStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$5
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        lXInfositeContentWidget5.prepareMapWidget();
                    }
                }, new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$6
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Throwable error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        error.printStackTrace();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe5, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe5, this.this$0.getDisposable());
                C78332b<Unit> showCleanlinessSummaryWidgetStream = lXInfositeContentWidgetViewModel.getShowCleanlinessSummaryWidgetStream();
                final LXInfositeContentWidget lXInfositeContentWidget6 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe6 = showCleanlinessSummaryWidgetStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$7
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        lXInfositeContentWidget6.prepareCleanlinessSummaryWidget();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe6, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe6, this.this$0.getDisposable());
                C78332b<Unit> showInclusionsStream = lXInfositeContentWidgetViewModel.getShowInclusionsStream();
                final LXInfositeContentWidget lXInfositeContentWidget7 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe7 = showInclusionsStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$8
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        lXInfositeContentWidget7.showInclusionsWidget();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe7, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe7, this.this$0.getDisposable());
                C78332b<Unit> showExclusionsStream = lXInfositeContentWidgetViewModel.getShowExclusionsStream();
                final LXInfositeContentWidget lXInfositeContentWidget8 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe8 = showExclusionsStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$9
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        lXInfositeContentWidget8.showExclusionsWidget();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe8, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe8, this.this$0.getDisposable());
                C78332b<Unit> showKnowBeforeBookStream = lXInfositeContentWidgetViewModel.getShowKnowBeforeBookStream();
                final LXInfositeContentWidget lXInfositeContentWidget9 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe9 = showKnowBeforeBookStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$10
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        lXInfositeContentWidget9.showKnowBeforeBookWidget();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe9, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe9, this.this$0.getDisposable());
                C78332b<Unit> showDateRangeWidgetStream = lXInfositeContentWidgetViewModel.getShowDateRangeWidgetStream();
                final LXInfositeContentWidget lXInfositeContentWidget10 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe10 = showDateRangeWidgetStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$11
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        lXInfositeContentWidget10.prepareDateRangeWidget();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe10, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe10, this.this$0.getDisposable());
                C78332b<UDSBannerWidgetViewModel> headerBannerViewModelStream = lXInfositeContentWidgetViewModel.getHeaderBannerViewModelStream();
                final LXInfositeContentWidget lXInfositeContentWidget11 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe11 = headerBannerViewModelStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$12
                    @Override // zs3.InterfaceC88517g
                    public final void accept(UDSBannerWidgetViewModel uDSBannerWidgetViewModel) {
                        lXInfositeContentWidget11.getHeaderBanner().setViewModel(uDSBannerWidgetViewModel);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe11, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe11, this.this$0.getDisposable());
                if (!lXInfositeContentWidgetViewModel.shouldShowFastTrackReviewOverviewEGTnL()) {
                    this.this$0.getReviewComposeWidget().setVisibility(8);
                } else if (this.this$0.getReviewComposeWidget().getParent() instanceof ViewGroup) {
                    C78332b<LXInfositeParams> showReviewWidgetStream = lXInfositeContentWidgetViewModel.getShowReviewWidgetStream();
                    final LXInfositeContentWidget lXInfositeContentWidget12 = this.this$0;
                    InterfaceC83962c interfaceC83962cSubscribe12 = showReviewWidgetStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$13
                        @Override // zs3.InterfaceC88517g
                        public final void accept(LXInfositeParams lXInfositeParams) {
                            LXInfositeContentWidget lXInfositeContentWidget13 = lXInfositeContentWidget12;
                            Intrinsics.m123812g(lXInfositeParams);
                            lXInfositeContentWidget13.showReviewOverviewComponent(lXInfositeParams);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe12, "subscribe(...)");
                    DisposableExtensionsKt.addTo(interfaceC83962cSubscribe12, this.this$0.getDisposable());
                }
                if (lXInfositeContentWidgetViewModel.shouldShowHighlightedReviewsEGTNL()) {
                    this.this$0.getHighlightedReviewView().setVisibility(0);
                    AbstractC80849q<R> abstractC80849qWithLatestFrom = lXInfositeContentWidgetViewModel.getHighlightedReviewsStream().withLatestFrom(lXInfositeContentWidgetViewModel.getSearchParamStream(), (InterfaceC88513c<? super LXBadgeRating, ? super U, ? extends R>) new InterfaceC88513c() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$14

                        /* compiled from: LXInfositeContentWidget.kt */
                        @Metadata(m122959d1 = {"\u0000\u0019\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001f\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"com/expedia/lx/infosite/view/LXInfositeContentWidget$viewModel$2$14$1", "", "Ljh1/d;", "kotlin.jvm.PlatformType", "highlightedReview", "Ljh1/d;", "getHighlightedReview", "()Ljh1/d;", "", "activityId", "Ljava/lang/String;", "getActivityId", "()Ljava/lang/String;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
                        /* renamed from: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$14$1 */
                        public static final class C161271 {
                            private final String activityId;
                            private final LXBadgeRating highlightedReview;

                            public C161271(LXBadgeRating lXBadgeRating, LXInfositeParcelableParams lXInfositeParcelableParams) {
                                this.highlightedReview = lXBadgeRating;
                                this.activityId = lXInfositeParcelableParams.getActivityId();
                            }

                            public final String getActivityId() {
                                return this.activityId;
                            }

                            public final LXBadgeRating getHighlightedReview() {
                                return this.highlightedReview;
                            }
                        }

                        @Override // zs3.InterfaceC88513c
                        public final C161271 apply(LXBadgeRating lXBadgeRating, LXInfositeParcelableParams lXInfositeParcelableParams) {
                            return new C161271(lXBadgeRating, lXInfositeParcelableParams);
                        }
                    });
                    final LXInfositeContentWidget lXInfositeContentWidget13 = this.this$0;
                    InterfaceC83962c interfaceC83962cSubscribe13 = abstractC80849qWithLatestFrom.subscribe((InterfaceC88517g<? super R>) new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$15
                        @Override // zs3.InterfaceC88517g
                        public final void accept(final LXInfositeContentWidget$viewModel$2$14.C161271 it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            ComposeView highlightedReviewView = lXInfositeContentWidget13.getHighlightedReviewView();
                            final LXInfositeContentWidget lXInfositeContentWidget14 = lXInfositeContentWidget13;
                            highlightedReviewView.setContent(C76975c.m241306c(1196011670, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$15.1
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
                                        C3049b.m12472S(1196011670, i14, -1, "com.expedia.lx.infosite.view.LXInfositeContentWidget.viewModel$delegate.<anonymous>.<anonymous>.<anonymous> (LXInfositeContentWidget.kt:200)");
                                    }
                                    C33416e c33416e = C33416e.f126056a;
                                    final LXInfositeContentWidget$viewModel$2$14.C161271 c161271 = it;
                                    final LXInfositeContentWidget lXInfositeContentWidget15 = lXInfositeContentWidget14;
                                    c33416e.m99020b(C76975c.m241308e(-1206002194, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget.viewModel.2.15.1.1

                                        /* compiled from: LXInfositeContentWidget.kt */
                                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                                        @SourceDebugExtension
                                        /* renamed from: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$15$1$1$1, reason: invalid class name and collision with other inner class name */
                                        public static final class C895161 implements Function2<InterfaceC3048a, Integer, Unit> {
                                            final /* synthetic */ LXInfositeContentWidget$viewModel$2$14.C161271 $it;
                                            final /* synthetic */ LXInfositeContentWidget this$0;

                                            public C895161(LXInfositeContentWidget$viewModel$2$14.C161271 c161271, LXInfositeContentWidget lXInfositeContentWidget) {
                                                this.$it = c161271;
                                                this.this$0 = lXInfositeContentWidget;
                                            }

                                            private static final boolean invoke$lambda$1(InterfaceC53449i1<Boolean> interfaceC53449i1) {
                                                return interfaceC53449i1.getValue().booleanValue();
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final void invoke$lambda$2(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
                                                interfaceC53449i1.setValue(Boolean.valueOf(z14));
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
                                                    C3049b.m12472S(1696676387, i14, -1, "com.expedia.lx.infosite.view.LXInfositeContentWidget.viewModel$delegate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LXInfositeContentWidget.kt:202)");
                                                }
                                                interfaceC3048a.mo12271u(1571209343);
                                                Object objMo12199O = interfaceC3048a.mo12199O();
                                                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                                                if (objMo12199O == companion.m12453a()) {
                                                    objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                                                    interfaceC3048a.mo12187I(objMo12199O);
                                                }
                                                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                                                interfaceC3048a.mo12262r();
                                                String activityId = this.$it.getActivityId();
                                                C77827b lxReviewsViewModelFactory = this.this$0.getLxReviewsViewModelFactory();
                                                boolean zInvoke$lambda$1 = invoke$lambda$1(interfaceC53449i1);
                                                jc3 jc3Var = jc3.f193602i;
                                                interfaceC3048a.mo12271u(1571223136);
                                                Object objMo12199O2 = interfaceC3048a.mo12199O();
                                                if (objMo12199O2 == companion.m12453a()) {
                                                    objMo12199O2 = 
                                                    /*  JADX ERROR: Method code generation error
                                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0066: CONSTRUCTOR (r6v5 'objMo12199O2' java.lang.Object) = (r9v1 'interfaceC53449i1' n0.i1 A[DONT_INLINE]) A[MD:(n0.i1<java.lang.Boolean>):void (m)] (LINE:16) call: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$15$1$1$1$1$1.<init>(n0.i1):void type: CONSTRUCTOR in method: com.expedia.lx.infosite.view.LXInfositeContentWidget.viewModel.2.15.1.1.1.invoke(androidx.compose.runtime.a, int):void, file: classes5.dex
                                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$15$1$1$1$1$1, state: NOT_LOADED
                                                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                        	... 25 more
                                                        */
                                                    /*
                                                        this = this;
                                                        r2 = r12 & 3
                                                        r4 = 2
                                                        if (r2 != r4) goto L10
                                                        boolean r2 = r11.mo12229d()
                                                        if (r2 != 0) goto Lc
                                                        goto L10
                                                    Lc:
                                                        r11.mo12256p()
                                                        return
                                                    L10:
                                                        boolean r2 = androidx.compose.runtime.C3049b.m12463J()
                                                        if (r2 == 0) goto L1f
                                                        r2 = -1
                                                        java.lang.String r5 = "com.expedia.lx.infosite.view.LXInfositeContentWidget.viewModel$delegate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LXInfositeContentWidget.kt:202)"
                                                        r6 = 1696676387(0x65213a23, float:4.758584E22)
                                                        androidx.compose.runtime.C3049b.m12472S(r6, r12, r2, r5)
                                                    L1f:
                                                        r1 = 1571209343(0x5da6c07f, float:1.50196793E18)
                                                        r11.mo12271u(r1)
                                                        java.lang.Object r1 = r11.mo12199O()
                                                        androidx.compose.runtime.a$a r8 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                                        java.lang.Object r2 = r8.m12453a()
                                                        if (r1 != r2) goto L3b
                                                        java.lang.Boolean r1 = java.lang.Boolean.FALSE
                                                        r2 = 0
                                                        n0.i1 r1 = kotlin.C53493s2.m167624k(r1, r2, r4, r2)
                                                        r11.mo12187I(r1)
                                                    L3b:
                                                        r9 = r1
                                                        n0.i1 r9 = (kotlin.InterfaceC53449i1) r9
                                                        r11.mo12262r()
                                                        com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$14$1 r1 = r10.$it
                                                        java.lang.String r1 = r1.getActivityId()
                                                        com.expedia.lx.infosite.view.LXInfositeContentWidget r2 = r10.this$0
                                                        vi1.b r2 = r2.getLxReviewsViewModelFactory()
                                                        boolean r4 = invoke$lambda$1(r9)
                                                        r5 = r4
                                                        md0.jc3 r4 = md0.jc3.f193602i
                                                        r6 = 1571223136(0x5da6f660, float:1.50386363E18)
                                                        r11.mo12271u(r6)
                                                        java.lang.Object r6 = r11.mo12199O()
                                                        java.lang.Object r7 = r8.m12453a()
                                                        if (r6 != r7) goto L6c
                                                        com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$15$1$1$1$1$1 r6 = new com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$15$1$1$1$1$1
                                                        r6.<init>(r9)
                                                        r11.mo12187I(r6)
                                                    L6c:
                                                        kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
                                                        r11.mo12262r()
                                                        int r7 = vi1.C77827b.f318842c
                                                        int r7 = r7 << 3
                                                        r7 = r7 | 27648(0x6c00, float:3.8743E-41)
                                                        r3 = r5
                                                        r5 = r6
                                                        r6 = r11
                                                        ni1.C55172h.m171715t(r1, r2, r3, r4, r5, r6, r7)
                                                        com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$14$1 r0 = r10.$it
                                                        jh1.d r0 = r0.getHighlightedReview()
                                                        java.lang.String r1 = "<get-highlightedReview>(...)"
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                                                        r1 = 1571234343(0x5da72227, float:1.5054039E18)
                                                        r11.mo12271u(r1)
                                                        java.lang.Object r1 = r11.mo12199O()
                                                        java.lang.Object r2 = r8.m12453a()
                                                        if (r1 != r2) goto La0
                                                        com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$15$1$1$1$2$1 r1 = new com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$15$1$1$1$2$1
                                                        r1.<init>(r9)
                                                        r11.mo12187I(r1)
                                                    La0:
                                                        r2 = r1
                                                        kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
                                                        r11.mo12262r()
                                                        int r1 = jh1.LXBadgeRating.f140708g
                                                        r4 = r1 | 432(0x1b0, float:6.05E-43)
                                                        r5 = 0
                                                        r1 = 1
                                                        r3 = r11
                                                        lh1.C44007y.m138384h(r0, r1, r2, r3, r4, r5)
                                                        boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                                                        if (r0 == 0) goto Lb9
                                                        androidx.compose.runtime.C3049b.m12471R()
                                                    Lb9:
                                                        return
                                                    */
                                                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.p125lx.infosite.view.LXInfositeContentWidget$viewModel$2$15.C161281.AnonymousClass1.C895161.invoke(androidx.compose.runtime.a, int):void");
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                                                invoke(interfaceC3048a2, num.intValue());
                                                return Unit.f159932a;
                                            }

                                            public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                                                if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                                    interfaceC3048a2.mo12256p();
                                                    return;
                                                }
                                                if (C3049b.m12463J()) {
                                                    C3049b.m12472S(-1206002194, i15, -1, "com.expedia.lx.infosite.view.LXInfositeContentWidget.viewModel$delegate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LXInfositeContentWidget.kt:201)");
                                                }
                                                kotlin.Function0.m31514c(C76975c.m241308e(1696676387, true, new C895161(c161271, lXInfositeContentWidget15), interfaceC3048a2, 54), interfaceC3048a2, 6);
                                                if (C3049b.m12463J()) {
                                                    C3049b.m12471R();
                                                }
                                            }
                                        }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                                        if (C3049b.m12463J()) {
                                            C3049b.m12471R();
                                        }
                                    }
                                }));
                            }
                        });
                        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe13, "subscribe(...)");
                        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe13, this.this$0.getDisposable());
                    }
                    C78332b<LXInfositeParcelableParams> searchParamStream = lXInfositeContentWidgetViewModel.getSearchParamStream();
                    final LXInfositeContentWidget lXInfositeContentWidget14 = this.this$0;
                    InterfaceC83962c interfaceC83962cSubscribe14 = searchParamStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$16
                        @Override // zs3.InterfaceC88517g
                        public final void accept(final LXInfositeParcelableParams lXInfositeParcelableParams) {
                            if (lXInfositeContentWidgetViewModel.shouldShowRecommendationCarousalEGTnL()) {
                                ComposeView recommendationCarousalComposeWidget = lXInfositeContentWidget14.getRecommendationCarousalComposeWidget();
                                if ((recommendationCarousalComposeWidget.getParent() instanceof ViewGroup) && recommendationCarousalComposeWidget.getVisibility() != 0) {
                                    recommendationCarousalComposeWidget.setVisibility(0);
                                }
                                String activityId = lXInfositeParcelableParams.getActivityId();
                                ActivityDateRangeInput activityDateRangeInput = new ActivityDateRangeInput(LocalDateGraphQLExtensionKt.toDateInput(lXInfositeParcelableParams.getEndDate()), LocalDateGraphQLExtensionKt.toDateInput(lXInfositeParcelableParams.getStartDate()));
                                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                                lXInfositeContentWidget14.showCarousalView(new LXInfositeParams(activityId, false, new ActivityDestinationInput(null, null, null, companion.m146519c(lXInfositeParcelableParams.getRegionId()), companion.m146519c(lXInfositeParcelableParams.getRegionName()), null, 39, null), activityDateRangeInput, 2, null));
                            }
                            ComposeView faqComposeWidget = lXInfositeContentWidget14.getFaqComposeWidget();
                            if ((faqComposeWidget.getParent() instanceof ViewGroup) && faqComposeWidget.getVisibility() != 0) {
                                faqComposeWidget.setVisibility(0);
                            }
                            ComposeView faqComposeWidget2 = lXInfositeContentWidget14.getFaqComposeWidget();
                            final LXInfositeContentWidget lXInfositeContentWidget15 = lXInfositeContentWidget14;
                            faqComposeWidget2.setContent(C76975c.m241306c(1020179699, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$16.3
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
                                        C3049b.m12472S(1020179699, i14, -1, "com.expedia.lx.infosite.view.LXInfositeContentWidget.viewModel$delegate.<anonymous>.<anonymous>.<anonymous> (LXInfositeContentWidget.kt:250)");
                                    }
                                    final LXInfositeParcelableParams lXInfositeParcelableParams2 = lXInfositeParcelableParams;
                                    final LXInfositeContentWidget lXInfositeContentWidget16 = lXInfositeContentWidget15;
                                    kotlin.Function0.m31514c(C76975c.m241308e(-849369890, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget.viewModel.2.16.3.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                                            invoke(interfaceC3048a2, num.intValue());
                                            return Unit.f159932a;
                                        }

                                        public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                                            if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                                interfaceC3048a2.mo12256p();
                                                return;
                                            }
                                            if (C3049b.m12463J()) {
                                                C3049b.m12472S(-849369890, i15, -1, "com.expedia.lx.infosite.view.LXInfositeContentWidget.viewModel$delegate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LXInfositeContentWidget.kt:251)");
                                            }
                                            C33416e c33416e = C33416e.f126056a;
                                            final LXInfositeParcelableParams lXInfositeParcelableParams3 = lXInfositeParcelableParams2;
                                            final LXInfositeContentWidget lXInfositeContentWidget17 = lXInfositeContentWidget16;
                                            c33416e.m99020b(C76975c.m241308e(-1339270522, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget.viewModel.2.16.3.1.1
                                                @Override // kotlin.jvm.functions.Function2
                                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                                                    invoke(interfaceC3048a3, num.intValue());
                                                    return Unit.f159932a;
                                                }

                                                public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                                                    if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                                        interfaceC3048a3.mo12256p();
                                                        return;
                                                    }
                                                    if (C3049b.m12463J()) {
                                                        C3049b.m12472S(-1339270522, i16, -1, "com.expedia.lx.infosite.view.LXInfositeContentWidget.viewModel$delegate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LXInfositeContentWidget.kt:252)");
                                                    }
                                                    C75635f.m236983n(lXInfositeParcelableParams3.getActivityId(), lXInfositeContentWidget17.getLxFaqViewModelFactory(), interfaceC3048a3, C77779b.f318629c << 3);
                                                    if (C3049b.m12463J()) {
                                                        C3049b.m12471R();
                                                    }
                                                }
                                            }, interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                                            if (C3049b.m12463J()) {
                                                C3049b.m12471R();
                                            }
                                        }
                                    }, interfaceC3048a, 54), interfaceC3048a, 6);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }));
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe14, "subscribe(...)");
                    DisposableExtensionsKt.addTo(interfaceC83962cSubscribe14, this.this$0.getDisposable());
                    ComposeView searchLoader = this.this$0.getSearchLoader();
                    if ((searchLoader.getParent() instanceof ViewGroup) && searchLoader.getVisibility() != 0) {
                        searchLoader.setVisibility(0);
                        this.this$0.showLoader();
                    }
                    C78332b<AndroidActivityDetailsActivityInfoQuery.DirectFeedbackLink> directFeedbackCallToActionStream = lXInfositeContentWidgetViewModel.getDirectFeedbackCallToActionStream();
                    final LXInfositeContentWidget lXInfositeContentWidget15 = this.this$0;
                    InterfaceC83962c interfaceC83962cSubscribe15 = directFeedbackCallToActionStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$18
                        @Override // zs3.InterfaceC88517g
                        public final void accept(AndroidActivityDetailsActivityInfoQuery.DirectFeedbackLink directFeedbackLink) {
                            lXInfositeContentWidget15.getDirectFeedbackLink().setVisibility(0);
                            LXInfositeContentWidget lXInfositeContentWidget16 = lXInfositeContentWidget15;
                            Intrinsics.m123812g(directFeedbackLink);
                            lXInfositeContentWidget16.showDirectFeedbackLink(directFeedbackLink);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe15, "subscribe(...)");
                    DisposableExtensionsKt.addTo(interfaceC83962cSubscribe15, this.this$0.getDisposable());
                    C78332b<Unit> scrollToOffersStream = lXInfositeContentWidgetViewModel.getScrollToOffersStream();
                    final LXInfositeContentWidget lXInfositeContentWidget16 = this.this$0;
                    final Context context2 = context;
                    InterfaceC83962c interfaceC83962cSubscribe16 = scrollToOffersStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$19
                        @Override // zs3.InterfaceC88517g
                        public final void accept(Unit unit) {
                            lXInfositeContentWidget16.isDateRangeWidgetInitialized();
                            lXInfositeContentWidget16.smoothScrollTo(0, ((int) lXInfositeContentWidget16.getDateRangeWidget().getY()) - C10637Ui.toolbarSizeWithStatusBar(context2));
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe16, "subscribe(...)");
                    DisposableExtensionsKt.addTo(interfaceC83962cSubscribe16, this.this$0.getDisposable());
                    C78332b<Boolean> showLoadingStream = lXInfositeContentWidgetViewModel.getShowLoadingStream();
                    final LXInfositeContentWidget lXInfositeContentWidget17 = this.this$0;
                    InterfaceC83962c interfaceC83962cSubscribe17 = showLoadingStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$20
                        @Override // zs3.InterfaceC88517g
                        public final void accept(Boolean bool) {
                            lXInfositeContentWidget17.getOfferComponentLoadingView().setVisibility(bool.booleanValue() ? 0 : 8);
                            ViewExtensionsKt.setVisibility(lXInfositeContentWidget17.getOffersComponentRecyclerView(), !bool.booleanValue());
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe17, "subscribe(...)");
                    DisposableExtensionsKt.addTo(interfaceC83962cSubscribe17, this.this$0.getDisposable());
                    C78332b<LXInfositeParams> sharedUIOffersComponentParamsStream = lXInfositeContentWidgetViewModel.getSharedUIOffersComponentParamsStream();
                    final LXInfositeContentWidget lXInfositeContentWidget18 = this.this$0;
                    InterfaceC83962c interfaceC83962cSubscribe18 = sharedUIOffersComponentParamsStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$21
                        @Override // zs3.InterfaceC88517g
                        public final void accept(LXInfositeParams p04) {
                            Intrinsics.checkNotNullParameter(p04, "p0");
                            lXInfositeContentWidget18.showSharedUIOffersComponent(p04);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe18, "subscribe(...)");
                    DisposableExtensionsKt.addTo(interfaceC83962cSubscribe18, this.this$0.getDisposable());
                    C78332b<Integer> sharedUIOffersComponentErrorStream = lXInfositeContentWidgetViewModel.getSharedUIOffersComponentErrorStream();
                    final LXInfositeContentWidget lXInfositeContentWidget19 = this.this$0;
                    InterfaceC83962c interfaceC83962cSubscribe19 = sharedUIOffersComponentErrorStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$22
                        @Override // zs3.InterfaceC88517g
                        public final void accept(Integer num) {
                            TextView offersComponentErrorView = lXInfositeContentWidget19.getOffersComponentErrorView();
                            Resources resources = lXInfositeContentWidget19.getResources();
                            Intrinsics.m123812g(num);
                            offersComponentErrorView.setText(resources.getString(num.intValue()));
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe19, "subscribe(...)");
                    DisposableExtensionsKt.addTo(interfaceC83962cSubscribe19, this.this$0.getDisposable());
                    InterfaceC83962c interfaceC83962cSubscribe20 = this.this$0.getAdapter().getViewModel().getPrepareCreateTripResponseStream().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$23
                        @Override // zs3.InterfaceC88517g
                        public final void accept(String str) {
                            lXInfositeContentWidgetViewModel.getPrepareCreateTripResponseStream().onNext(str);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe20, "subscribe(...)");
                    DisposableExtensionsKt.addTo(interfaceC83962cSubscribe20, this.this$0.getDisposable());
                    C78331a<Boolean> c78331aIsOneKeyEnabled = lXInfositeContentWidgetViewModel.isOneKeyEnabled();
                    final LXInfositeContentWidget lXInfositeContentWidget20 = this.this$0;
                    InterfaceC83962c interfaceC83962cSubscribe21 = c78331aIsOneKeyEnabled.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$24
                        @Override // zs3.InterfaceC88517g
                        public final void accept(Boolean bool) {
                            if (bool.booleanValue()) {
                                lXInfositeContentWidget20.showOneKeyMessagingCard();
                                lXInfositeContentWidget20.showOneKeyBanner();
                            }
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe21, "subscribe(...)");
                    DisposableExtensionsKt.addTo(interfaceC83962cSubscribe21, this.this$0.getDisposable());
                    C78331a<LocalDate> dateChangePublishSubject = this.this$0.getViewModel().getOffersWidgetViewModel().getDateChangePublishSubject();
                    final LXInfositeContentWidget lXInfositeContentWidget21 = this.this$0;
                    InterfaceC83962c interfaceC83962cSubscribe22 = dateChangePublishSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget$viewModel$2$25
                        @Override // zs3.InterfaceC88517g
                        public final void accept(LocalDate localDate) {
                            lXInfositeContentWidgetViewModel.getShowLoadingStream().onNext(Boolean.TRUE);
                            OffersComponentRecyclerViewAdapter adapter = lXInfositeContentWidget21.getAdapter();
                            Intrinsics.m123812g(localDate);
                            adapter.onSelectedDateListener(localDate);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe22, "subscribe(...)");
                    DisposableExtensionsKt.addTo(interfaceC83962cSubscribe22, this.this$0.getDisposable());
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final OffersComponentRecyclerViewAdapter adapter_delegate$lambda$0(Context context) {
            return new OffersComponentRecyclerViewAdapter(new ViewInflaterProvider(context), ContextExtensionsKt.getParentActivity(context));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ActivitiySearchCriteriaInput createSearchCriteria(ActivityDateRangeInput activityDateRange) {
            DateInput endDate;
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            return new ActivitiySearchCriteriaInput(new PrimaryActivitySearchCriteriaInput(companion.m146518b((activityDateRange == null || (endDate = activityDateRange.getEndDate()) == null) ? null : new ActivitySearchCriteriaDateRangeInput(endDate, activityDateRange.getStartDate())), companion.m146517a()), AbstractC46506w0.a.f186573b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final OffersComponentRecyclerViewAdapter getAdapter() {
            return (OffersComponentRecyclerViewAdapter) this.adapter.getValue();
        }

        private final void launchTrips() {
            Object context = getContext();
            InterfaceC4149x interfaceC4149x = context instanceof InterfaceC4149x ? (InterfaceC4149x) context : null;
            if (interfaceC4149x != null) {
                getViewModel().getTripsNavigationEventProducer().getNavigateToTrips().m18669j(interfaceC4149x, new InterfaceC4106k0() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget$launchTrips$lambda$6$$inlined$observeEvent$1
                    @Override // androidx.view.InterfaceC4106k0
                    public final void onChanged(Event<? extends T> event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        T contentIfNotHandled = event.getContentIfNotHandled();
                        if (contentIfNotHandled != null) {
                            TripsAction tripsAction = (TripsAction) contentIfNotHandled;
                            Context context2 = this.this$0.getContext();
                            Activity activity = context2 instanceof Activity ? (Activity) context2 : null;
                            if (activity != null) {
                                this.this$0.getViewModel().getTripsNavUtils().launchTripsInModalScreen(activity, tripsAction);
                            }
                        }
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void prepareAmenityWidget() {
            if (getAmenityWidgetViewStub().getParent() instanceof ViewGroup) {
                View viewInflate = getAmenityWidgetViewStub().inflate();
                Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.lx.infosite.amenity.view.LXAmenityWidget");
                ((LXAmenityWidget) viewInflate).setViewModel(getViewModel().getAmenityWidgetViewModel());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void prepareCleanlinessSummaryWidget() {
            View viewInflate = getCleanlinessSummaryViewStub().inflate();
            Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.lx.infosite.cleanliness.LXCleanlinessSummaryWidget");
            LXCleanlinessSummaryWidget lXCleanlinessSummaryWidget = (LXCleanlinessSummaryWidget) viewInflate;
            this.cleanlinessSummaryWidget = lXCleanlinessSummaryWidget;
            if (lXCleanlinessSummaryWidget != null) {
                lXCleanlinessSummaryWidget.setViewModel(getViewModel().getCleanlinessSummaryViewModel());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void prepareDateRangeWidget() {
            if (getDateRangeWidgetViewStub().getParent() instanceof ViewGroup) {
                View viewInflate = getDateRangeWidgetViewStub().inflate();
                Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.lx.infosite.date.view.LXDateRangeWidget");
                setDateRangeWidget((LXDateRangeWidget) viewInflate);
                getDateRangeWidget().setViewModel(getViewModel().getDateRangeWidgetViewModel());
                getViewModel().getStickySelectTicketVisibilityStream().onNext(Boolean.TRUE);
                getDateRangeWidget().registerSelectDateListener(new LXSelectedDateListener() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget.prepareDateRangeWidget.1
                    @Override // com.expedia.p125lx.infosite.date.interfaces.LXSelectedDateListener
                    public void onSelectedDateListener(LocalDate selectedDate) {
                        Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
                        LXInfositeContentWidget.this.getViewModel().getOffersWidgetViewModel().getDateChangePublishSubject().onNext(selectedDate);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void prepareGallery(List<? extends IMedia> mediaList) {
            getInfositeGallery().setDataSource(mediaList);
            getInfositeGallery().setOnItemClickListener(this);
            getInfositeGallery().addImageViewCreatedListener(this);
            getInfositeGallery().scrollToPosition(0);
            getInfositeGallery().setOnItemChangeListener(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void prepareMapWidget() {
            if (getMapWidgetViewStub().getParent() instanceof ViewGroup) {
                View viewInflate = getMapWidgetViewStub().inflate();
                Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.lx.infosite.map.view.LXMapContainer");
                LXMapContainer lXMapContainer = (LXMapContainer) viewInflate;
                lXMapContainer.setViewModel(getViewModel().getMapWidgetViewModel());
                lXMapContainer.setupMap();
                lXMapContainer.getMiniMapClickedStream().subscribe(getViewModel().getMapClickedStream());
            }
        }

        private final void resizeImageViews(int index) {
            RecyclerView.AbstractC4670h adapter = getInfositeGallery().getAdapter();
            Integer numValueOf = adapter != null ? Integer.valueOf(adapter.getItemCount()) : null;
            if (numValueOf == null || index < 0 || index > numValueOf.intValue()) {
                return;
            }
            RecyclerView.AbstractC4667e0 abstractC4667e0FindViewHolderForAdapterPosition = getInfositeGallery().findViewHolderForAdapterPosition(index);
            RecyclerGallery.RecyclerAdapter.GalleryViewHolder galleryViewHolder = abstractC4667e0FindViewHolderForAdapterPosition instanceof RecyclerGallery.RecyclerAdapter.GalleryViewHolder ? (RecyclerGallery.RecyclerAdapter.GalleryViewHolder) abstractC4667e0FindViewHolderForAdapterPosition : null;
            if ((galleryViewHolder != null ? galleryViewHolder.mImageView : null) != null) {
                galleryViewHolder.mImageView.getLayoutParams().height = getResources().getDimensionPixelSize(C16007R.dimen.gallery_height);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void showAboutActivitySection() {
            if (getAboutActivityWidgetViewStub().getParent() instanceof ViewGroup) {
                View viewInflate = getAboutActivityWidgetViewStub().inflate();
                Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.lx.infosite.activityinfo.view.LXActivityInfoWidget");
                ((LXActivityInfoWidget) viewInflate).setViewModel(getViewModel().getAboutActivityWidgetViewModel());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void showCarousalView(final LXInfositeParams lxInfositeParams) {
            getRecommendationCarousalComposeWidget().setContent(C76975c.m241306c(1753076042, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget.showCarousalView.1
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
                        C3049b.m12472S(1753076042, i14, -1, "com.expedia.lx.infosite.view.LXInfositeContentWidget.showCarousalView.<anonymous> (LXInfositeContentWidget.kt:301)");
                    }
                    final LXInfositeContentWidget lXInfositeContentWidget = LXInfositeContentWidget.this;
                    final LXInfositeParams lXInfositeParams = lxInfositeParams;
                    kotlin.Function0.m31514c(C76975c.m241308e(-1966949569, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget.showCarousalView.1.1

                        /* compiled from: LXInfositeContentWidget.kt */
                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @SourceDebugExtension
                        /* renamed from: com.expedia.lx.infosite.view.LXInfositeContentWidget$showCarousalView$1$1$1, reason: invalid class name and collision with other inner class name */
                        public static final class C895121 implements Function2<InterfaceC3048a, Integer, Unit> {
                            final /* synthetic */ LXInfositeParams $lxInfositeParams;
                            final /* synthetic */ LXInfositeContentWidget this$0;

                            public C895121(LXInfositeContentWidget lXInfositeContentWidget, LXInfositeParams lXInfositeParams) {
                                this.this$0 = lXInfositeContentWidget;
                                this.$lxInfositeParams = lXInfositeParams;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(LXInfositeContentWidget lXInfositeContentWidget, LXInfositeParams lXInfositeParams, AbstractC60047a it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                lXInfositeContentWidget.interactionCall(it, lXInfositeParams);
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
                                    C3049b.m12472S(413226647, i14, -1, "com.expedia.lx.infosite.view.LXInfositeContentWidget.showCarousalView.<anonymous>.<anonymous>.<anonymous> (LXInfositeContentWidget.kt:303)");
                                }
                                C57500h lxCarouselViewModelFactory = this.this$0.getLxCarouselViewModelFactory();
                                LXCarouselDataHelper lXCarouselDataHelper = new LXCarouselDataHelper(this.$lxInfositeParams.getActivityId(), this.$lxInfositeParams.getActivityDateRangeInput(), this.$lxInfositeParams.getActivityDestinationInput(), null, null, null, null, EnumC36643j.f140746d, null, 376, null);
                                interfaceC3048a.mo12271u(-1714117707);
                                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12203Q(this.$lxInfositeParams);
                                final LXInfositeContentWidget lXInfositeContentWidget = this.this$0;
                                final LXInfositeParams lXInfositeParams = this.$lxInfositeParams;
                                Object objMo12199O = interfaceC3048a.mo12199O();
                                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O = new Function1() { // from class: com.expedia.lx.infosite.view.d
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return LXInfositeContentWidget.C161201.AnonymousClass1.C895121.invoke$lambda$1$lambda$0(lXInfositeContentWidget, lXInfositeParams, (AbstractC60047a) obj);
                                        }
                                    };
                                    interfaceC3048a.mo12187I(objMo12199O);
                                }
                                interfaceC3048a.mo12262r();
                                C57498f.m179620i(lxCarouselViewModelFactory, null, lXCarouselDataHelper, (Function1) objMo12199O, interfaceC3048a, C57500h.f228542c | (LXCarouselDataHelper.f140733j << 6), 2);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                            invoke(interfaceC3048a2, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                            if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                interfaceC3048a2.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(-1966949569, i15, -1, "com.expedia.lx.infosite.view.LXInfositeContentWidget.showCarousalView.<anonymous>.<anonymous> (LXInfositeContentWidget.kt:302)");
                            }
                            C33416e.f126056a.m99020b(C76975c.m241308e(413226647, true, new C895121(lXInfositeContentWidget, lXInfositeParams), interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a, 54), interfaceC3048a, 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void showDirectFeedbackLink(final AndroidActivityDetailsActivityInfoQuery.DirectFeedbackLink directFeedbackCallToAction) {
            getDirectFeedbackLink().setContent(C76975c.m241306c(-1148346516, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget.showDirectFeedbackLink.1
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
                        C3049b.m12472S(-1148346516, i14, -1, "com.expedia.lx.infosite.view.LXInfositeContentWidget.showDirectFeedbackLink.<anonymous> (LXInfositeContentWidget.kt:398)");
                    }
                    C33416e c33416e = C33416e.f126056a;
                    final AndroidActivityDetailsActivityInfoQuery.DirectFeedbackLink directFeedbackLink = directFeedbackCallToAction;
                    c33416e.m99020b(C76975c.m241308e(409374916, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget.showDirectFeedbackLink.1.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                            invoke(interfaceC3048a2, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                            if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                interfaceC3048a2.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(409374916, i15, -1, "com.expedia.lx.infosite.view.LXInfositeContentWidget.showDirectFeedbackLink.<anonymous>.<anonymous> (LXInfositeContentWidget.kt:399)");
                            }
                            final AndroidActivityDetailsActivityInfoQuery.DirectFeedbackLink directFeedbackLink2 = directFeedbackLink;
                            kotlin.Function0.m31514c(C76975c.m241308e(272835705, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget.showDirectFeedbackLink.1.1.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                                    invoke(interfaceC3048a3, num.intValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                                    if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                        interfaceC3048a3.mo12256p();
                                        return;
                                    }
                                    if (C3049b.m12463J()) {
                                        C3049b.m12472S(272835705, i16, -1, "com.expedia.lx.infosite.view.LXInfositeContentWidget.showDirectFeedbackLink.<anonymous>.<anonymous>.<anonymous> (LXInfositeContentWidget.kt:400)");
                                    }
                                    DirectFeedbackCallToAction directFeedbackCallToAction2 = directFeedbackLink2.getFeedbackFormAction().getDirectFeedbackCallToAction();
                                    Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
                                    C18518c c18518c = C18518c.f60317a;
                                    int i17 = C18518c.f60318b;
                                    C38502x.m115123G(directFeedbackCallToAction2, C1998d1.m7349l(modifierM7573h, c18518c.m48112A5(interfaceC3048a3, i17), c18518c.m48136D5(interfaceC3048a3, i17)), null, null, false, interfaceC3048a3, 0, 28);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }, interfaceC3048a2, 54), interfaceC3048a2, 6);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void showExclusionsWidget() {
            View viewInflate = getExclusionsViewStub().inflate();
            Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.lx.infosite.expandableinfo.LXExpandableInfoWidget");
            setExclusionsWidget((LXExpandableInfoWidget) viewInflate);
            getExclusionsWidget().setViewModel(getViewModel().getExclusionsWidgetViewModel());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void showHighlightsSection() {
            if (getHighlightsWidgetViewStub().getParent() instanceof ViewGroup) {
                View viewInflate = getHighlightsWidgetViewStub().inflate();
                Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.lx.infosite.activityinfo.view.LXActivityInfoWidget");
                ((LXActivityInfoWidget) viewInflate).setViewModel(getViewModel().getHighlightsWidgetViewModel());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void showInclusionsWidget() {
            if (getInclusionsViewStub().getParent() instanceof ViewGroup) {
                View viewInflate = getInclusionsViewStub().inflate();
                Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.lx.infosite.expandableinfo.LXExpandableInfoWidget");
                setInclusionsWidget((LXExpandableInfoWidget) viewInflate);
                getInclusionsWidget().setViewModel(getViewModel().getInclusionsWidgetViewModel());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void showKnowBeforeBookWidget() {
            View viewInflate = getKnowBeforeBookViewStub().inflate();
            Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.lx.infosite.expandableinfo.LXExpandableInfoWidget");
            setKnowBeforeBookWidget((LXExpandableInfoWidget) viewInflate);
            getKnowBeforeBookWidget().setViewModel(getViewModel().getKnowBeforeBookWidgetViewModel());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void showOneKeyBanner() {
            C84086k.m264625d(this.uiScope, null, null, new C161221(null), 3, null);
            getOneKeyBanner().setContent(C76975c.m241306c(987769287, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget.showOneKeyBanner.2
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
                        C3049b.m12472S(987769287, i14, -1, "com.expedia.lx.infosite.view.LXInfositeContentWidget.showOneKeyBanner.<anonymous> (LXInfositeContentWidget.kt:461)");
                    }
                    C33416e c33416e = C33416e.f126056a;
                    final LXInfositeContentWidget lXInfositeContentWidget = LXInfositeContentWidget.this;
                    c33416e.m99020b(C76975c.m241308e(230269727, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget.showOneKeyBanner.2.1

                        /* compiled from: LXInfositeContentWidget.kt */
                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @SourceDebugExtension
                        /* renamed from: com.expedia.lx.infosite.view.LXInfositeContentWidget$showOneKeyBanner$2$1$1, reason: invalid class name and collision with other inner class name */
                        public static final class C895141 implements Function2<InterfaceC3048a, Integer, Unit> {
                            final /* synthetic */ LXInfositeContentWidget this$0;

                            public C895141(LXInfositeContentWidget lXInfositeContentWidget) {
                                this.this$0 = lXInfositeContentWidget;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(LXInfositeContentWidget lXInfositeContentWidget, boolean z14) {
                                lXInfositeContentWidget.getViewModel().getShowLoadingStream().onNext(Boolean.TRUE);
                                lXInfositeContentWidget.getViewModel().getSwpParamsUpdate().onNext(Boolean.valueOf(z14));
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
                                    C3049b.m12472S(-650787372, i14, -1, "com.expedia.lx.infosite.view.LXInfositeContentWidget.showOneKeyBanner.<anonymous>.<anonymous>.<anonymous> (LXInfositeContentWidget.kt:463)");
                                }
                                Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
                                C18518c c18518c = C18518c.f60317a;
                                int i15 = C18518c.f60318b;
                                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7349l(modifierM7573h, c18518c.m48112A5(interfaceC3048a, i15), c18518c.m48136D5(interfaceC3048a, i15)), "OneKey Component");
                                InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(this.this$0.getViewModel().getOneKeyBannerState(), null, interfaceC3048a, 0, 1);
                                interfaceC3048a.mo12271u(-1966806435);
                                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                                final LXInfositeContentWidget lXInfositeContentWidget = this.this$0;
                                Object objMo12199O = interfaceC3048a.mo12199O();
                                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O = new Function1() { // from class: com.expedia.lx.infosite.view.e
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return LXInfositeContentWidget.C161232.AnonymousClass1.C895141.invoke$lambda$1$lambda$0(lXInfositeContentWidget, ((Boolean) obj).booleanValue());
                                        }
                                    };
                                    interfaceC3048a.mo12187I(objMo12199O);
                                }
                                interfaceC3048a.mo12262r();
                                OneKeyBurnSwitchAction oneKeyBurnSwitchAction = new OneKeyBurnSwitchAction((Function1) objMo12199O);
                                LXInfositeContentWidget lXInfositeContentWidget2 = this.this$0;
                                interfaceC3048a.mo12271u(-1966797415);
                                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(lXInfositeContentWidget2);
                                Object objMo12199O2 = interfaceC3048a.mo12199O();
                                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O2 = new LXInfositeContentWidget$showOneKeyBanner$2$1$1$2$1(lXInfositeContentWidget2);
                                    interfaceC3048a.mo12187I(objMo12199O2);
                                }
                                interfaceC3048a.mo12262r();
                                Function1 function1 = (Function1) ((KFunction) objMo12199O2);
                                LXInfositeContentWidget lXInfositeContentWidget3 = this.this$0;
                                interfaceC3048a.mo12271u(-1966795079);
                                boolean zMo12203Q3 = interfaceC3048a.mo12203Q(lXInfositeContentWidget3);
                                Object objMo12199O3 = interfaceC3048a.mo12199O();
                                if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O3 = new LXInfositeContentWidget$showOneKeyBanner$2$1$1$3$1(lXInfositeContentWidget3);
                                    interfaceC3048a.mo12187I(objMo12199O3);
                                }
                                interfaceC3048a.mo12262r();
                                C52337m.m164595c(modifierM15206a, interfaceC53426d3M167615b, EnumC68178c.f272728e, oneKeyBurnSwitchAction, new OneKeyMessagingCardAction(function1, (Function1) ((KFunction) objMo12199O3)), this.this$0.getViewModel().getPageIdentity(), interfaceC3048a, (OneKeyBurnSwitchAction.f209540b << 9) | 384 | (OneKeyMessagingCardAction.f209596c << 12) | (UISPrimePageIdentity.f272094d << 15), 0);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                            invoke(interfaceC3048a2, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                            if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                interfaceC3048a2.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(230269727, i15, -1, "com.expedia.lx.infosite.view.LXInfositeContentWidget.showOneKeyBanner.<anonymous>.<anonymous> (LXInfositeContentWidget.kt:462)");
                            }
                            kotlin.Function0.m31514c(C76975c.m241308e(-650787372, true, new C895141(lXInfositeContentWidget), interfaceC3048a2, 54), interfaceC3048a2, 6);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void showOneKeyMessagingCard() {
            C84086k.m264625d(this.uiScope, null, null, new C161241(null), 3, null);
            getOneKeyMessagingCard().setContent(C76975c.m241306c(211531199, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget.showOneKeyMessagingCard.2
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
                        C3049b.m12472S(211531199, i14, -1, "com.expedia.lx.infosite.view.LXInfositeContentWidget.showOneKeyMessagingCard.<anonymous> (LXInfositeContentWidget.kt:421)");
                    }
                    C33416e c33416e = C33416e.f126056a;
                    final LXInfositeContentWidget lXInfositeContentWidget = LXInfositeContentWidget.this;
                    c33416e.m99020b(C76975c.m241308e(658475367, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget.showOneKeyMessagingCard.2.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                            invoke(interfaceC3048a2, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                            if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                interfaceC3048a2.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(658475367, i15, -1, "com.expedia.lx.infosite.view.LXInfositeContentWidget.showOneKeyMessagingCard.<anonymous>.<anonymous> (LXInfositeContentWidget.kt:422)");
                            }
                            final LXInfositeContentWidget lXInfositeContentWidget2 = lXInfositeContentWidget;
                            kotlin.Function0.m31514c(C76975c.m241308e(309190930, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget.showOneKeyMessagingCard.2.1.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                                    invoke(interfaceC3048a3, num.intValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                                    if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                        interfaceC3048a3.mo12256p();
                                        return;
                                    }
                                    if (C3049b.m12463J()) {
                                        C3049b.m12472S(309190930, i16, -1, "com.expedia.lx.infosite.view.LXInfositeContentWidget.showOneKeyMessagingCard.<anonymous>.<anonymous>.<anonymous> (LXInfositeContentWidget.kt:423)");
                                    }
                                    Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "OneKey Banner");
                                    C18518c c18518c = C18518c.f60317a;
                                    int i17 = C18518c.f60318b;
                                    Modifier modifierM7349l = C1998d1.m7349l(modifierM15206a, c18518c.m48112A5(interfaceC3048a3, i17), c18518c.m48136D5(interfaceC3048a3, i17));
                                    InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(lXInfositeContentWidget2.getViewModel().getOneKeyMessagingCardState(), null, interfaceC3048a3, 0, 1);
                                    LXInfositeContentWidget lXInfositeContentWidget3 = lXInfositeContentWidget2;
                                    interfaceC3048a3.mo12271u(-943733357);
                                    boolean zMo12203Q = interfaceC3048a3.mo12203Q(lXInfositeContentWidget3);
                                    Object objMo12199O = interfaceC3048a3.mo12199O();
                                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                        objMo12199O = new LXInfositeContentWidget$showOneKeyMessagingCard$2$1$1$1$1(lXInfositeContentWidget3);
                                        interfaceC3048a3.mo12187I(objMo12199O);
                                    }
                                    interfaceC3048a3.mo12262r();
                                    Function1 function1 = (Function1) ((KFunction) objMo12199O);
                                    LXInfositeContentWidget lXInfositeContentWidget4 = lXInfositeContentWidget2;
                                    interfaceC3048a3.mo12271u(-943730253);
                                    boolean zMo12203Q2 = interfaceC3048a3.mo12203Q(lXInfositeContentWidget4);
                                    Object objMo12199O2 = interfaceC3048a3.mo12199O();
                                    if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                                        objMo12199O2 = new LXInfositeContentWidget$showOneKeyMessagingCard$2$1$1$2$1(lXInfositeContentWidget4);
                                        interfaceC3048a3.mo12187I(objMo12199O2);
                                    }
                                    interfaceC3048a3.mo12262r();
                                    C55303r.m172094t(interfaceC53426d3M167615b, modifierM7349l, EnumC68178c.f272728e, new OneKeyMessagingCardAction(function1, (Function1) ((KFunction) objMo12199O2)), lXInfositeContentWidget2.getViewModel().getPageIdentity(), interfaceC3048a3, (OneKeyMessagingCardAction.f209596c << 9) | 384 | (UISPrimePageIdentity.f272094d << 12), 0);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }, interfaceC3048a2, 54), interfaceC3048a2, 6);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void showReviewOverviewComponent(final LXInfositeParams lxInfositeParams) {
            getReviewComposeWidget().setVisibility(0);
            getReviewComposeWidget().setContent(C76975c.m241306c(1528560245, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.infosite.view.LXInfositeContentWidget.showReviewOverviewComponent.1

                /* compiled from: LXInfositeContentWidget.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.lx.infosite.view.LXInfositeContentWidget$showReviewOverviewComponent$1$1, reason: invalid class name */
                public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                    final /* synthetic */ LXInfositeParams $lxInfositeParams;
                    final /* synthetic */ LXInfositeContentWidget this$0;

                    public AnonymousClass1(LXInfositeParams lXInfositeParams, LXInfositeContentWidget lXInfositeContentWidget) {
                        this.$lxInfositeParams = lXInfositeParams;
                        this.this$0 = lXInfositeContentWidget;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(LXInfositeContentWidget lXInfositeContentWidget, LXInfositeParams lXInfositeParams, String str) {
                        LXNavigator navigator = lXInfositeContentWidget.getViewModel().getLxDependencySource().getNavigator();
                        Context context = lXInfositeContentWidget.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        String activityId = lXInfositeParams.getActivityId();
                        if (str == null) {
                            str = "0";
                        }
                        navigator.goToReviewsActivity(context, activityId, str);
                        return Unit.f159932a;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(LXInfositeContentWidget lXInfositeContentWidget, String url) {
                        Intrinsics.checkNotNullParameter(url, "url");
                        LXNavigator navigator = lXInfositeContentWidget.getViewModel().getLxDependencySource().getNavigator();
                        Context context = lXInfositeContentWidget.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        navigator.startActivityFromDeepLink(context, url);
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
                            C3049b.m12472S(1116543259, i14, -1, "com.expedia.lx.infosite.view.LXInfositeContentWidget.showReviewOverviewComponent.<anonymous>.<anonymous> (LXInfositeContentWidget.kt:609)");
                        }
                        String activityId = this.$lxInfositeParams.getActivityId();
                        ActivitiySearchCriteriaInput activitiySearchCriteriaInputCreateSearchCriteria = this.this$0.createSearchCriteria(this.$lxInfositeParams.getActivityDateRangeInput());
                        interfaceC3048a.mo12271u(1712114961);
                        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12203Q(this.$lxInfositeParams);
                        final LXInfositeContentWidget lXInfositeContentWidget = this.this$0;
                        final LXInfositeParams lXInfositeParams = this.$lxInfositeParams;
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function1() { // from class: com.expedia.lx.infosite.view.f
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return LXInfositeContentWidget.C161261.AnonymousClass1.invoke$lambda$1$lambda$0(lXInfositeContentWidget, lXInfositeParams, (String) obj);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        Function1 function1 = (Function1) objMo12199O;
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12271u(1712125223);
                        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0);
                        final LXInfositeContentWidget lXInfositeContentWidget2 = this.this$0;
                        Object objMo12199O2 = interfaceC3048a.mo12199O();
                        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function1() { // from class: com.expedia.lx.infosite.view.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return LXInfositeContentWidget.C161261.AnonymousClass1.invoke$lambda$3$lambda$2(lXInfositeContentWidget2, (String) obj);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O2);
                        }
                        interfaceC3048a.mo12262r();
                        C57528b.m179708b(activityId, activitiySearchCriteriaInputCreateSearchCriteria, function1, (Function1) objMo12199O2, interfaceC3048a, 0);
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
                        C3049b.m12472S(1528560245, i14, -1, "com.expedia.lx.infosite.view.LXInfositeContentWidget.showReviewOverviewComponent.<anonymous> (LXInfositeContentWidget.kt:608)");
                    }
                    kotlin.Function0.m31516e(C76975c.m241308e(1116543259, true, new AnonymousClass1(lxInfositeParams, this), interfaceC3048a, 54), interfaceC3048a, 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void showSharedUIOffersComponent(LXInfositeParams infositeParams) {
            getOffersComponentRecyclerView().setAdapter(getAdapter());
            getAdapter().getViewModel().setInfositeParams(infositeParams);
            getViewModel().getOffersList(infositeParams);
        }

        private final void updateGalleryChildrenHeights(int index) {
            resizeImageViews(index);
            resizeImageViews(index - 1);
            resizeImageViews(index + 1);
        }

        public final void cleanUp() {
            LXCleanlinessSummaryWidget lXCleanlinessSummaryWidget = this.cleanlinessSummaryWidget;
            if (lXCleanlinessSummaryWidget != null) {
                lXCleanlinessSummaryWidget.cleanUp();
            }
            getPriceWidget().cleanUp();
            this.cleanlinessSummaryWidget = null;
            getFaqComposeWidget().disposeComposition();
            this.disposable.m264282e();
            C84107p0.m264717d(this.uiScope, null, 1, null);
        }

        @NotNull
        public final ViewStub getAboutActivityWidgetViewStub() {
            return (ViewStub) this.aboutActivityWidgetViewStub.getValue(this, $$delegatedProperties[9]);
        }

        @NotNull
        public final ViewStub getAmenityWidgetViewStub() {
            return (ViewStub) this.amenityWidgetViewStub.getValue(this, $$delegatedProperties[8]);
        }

        public final ChromeTabsHelper getChromeTabsHelper() {
            return this.chromeTabsHelper;
        }

        @NotNull
        public final ViewStub getCleanlinessSummaryViewStub() {
            return (ViewStub) this.cleanlinessSummaryViewStub.getValue(this, $$delegatedProperties[12]);
        }

        @NotNull
        public final LXDateRangeWidget getDateRangeWidget() {
            LXDateRangeWidget lXDateRangeWidget = this.dateRangeWidget;
            if (lXDateRangeWidget != null) {
                return lXDateRangeWidget;
            }
            Intrinsics.m123828w("dateRangeWidget");
            return null;
        }

        @NotNull
        public final ViewStub getDateRangeWidgetViewStub() {
            return (ViewStub) this.dateRangeWidgetViewStub.getValue(this, $$delegatedProperties[16]);
        }

        @NotNull
        public final ComposeView getDirectFeedbackLink() {
            return (ComposeView) this.directFeedbackLink.getValue(this, $$delegatedProperties[20]);
        }

        @NotNull
        public final LXDiscountWidget getDiscountWidget() {
            return (LXDiscountWidget) this.discountWidget.getValue(this, $$delegatedProperties[3]);
        }

        @NotNull
        public final C83961b getDisposable() {
            return this.disposable;
        }

        @NotNull
        public final ViewStub getExclusionsViewStub() {
            return (ViewStub) this.exclusionsViewStub.getValue(this, $$delegatedProperties[14]);
        }

        @NotNull
        public final LXExpandableInfoWidget getExclusionsWidget() {
            LXExpandableInfoWidget lXExpandableInfoWidget = this.exclusionsWidget;
            if (lXExpandableInfoWidget != null) {
                return lXExpandableInfoWidget;
            }
            Intrinsics.m123828w("exclusionsWidget");
            return null;
        }

        @NotNull
        public final ComposeView getFaqComposeWidget() {
            return (ComposeView) this.faqComposeWidget.getValue(this, $$delegatedProperties[24]);
        }

        @NotNull
        public final UDSBannerWidgetWithChromeTabsSupport getHeaderBanner() {
            return (UDSBannerWidgetWithChromeTabsSupport) this.headerBanner.getValue(this, $$delegatedProperties[0]);
        }

        @NotNull
        public final ComposeView getHighlightedReviewView() {
            return (ComposeView) this.highlightedReviewView.getValue(this, $$delegatedProperties[6]);
        }

        @NotNull
        public final ViewStub getHighlightsWidgetViewStub() {
            return (ViewStub) this.highlightsWidgetViewStub.getValue(this, $$delegatedProperties[10]);
        }

        @NotNull
        public final ViewStub getInclusionsViewStub() {
            return (ViewStub) this.inclusionsViewStub.getValue(this, $$delegatedProperties[13]);
        }

        @NotNull
        public final LXExpandableInfoWidget getInclusionsWidget() {
            LXExpandableInfoWidget lXExpandableInfoWidget = this.inclusionsWidget;
            if (lXExpandableInfoWidget != null) {
                return lXExpandableInfoWidget;
            }
            Intrinsics.m123828w("inclusionsWidget");
            return null;
        }

        @NotNull
        public final RecyclerGallery getInfositeGallery() {
            return (RecyclerGallery) this.infositeGallery.getValue(this, $$delegatedProperties[2]);
        }

        @NotNull
        public final LinearLayout getInfositeGalleryContainer() {
            return (LinearLayout) this.infositeGalleryContainer.getValue(this, $$delegatedProperties[1]);
        }

        @NotNull
        public final ViewStub getKnowBeforeBookViewStub() {
            return (ViewStub) this.knowBeforeBookViewStub.getValue(this, $$delegatedProperties[15]);
        }

        @NotNull
        public final LXExpandableInfoWidget getKnowBeforeBookWidget() {
            LXExpandableInfoWidget lXExpandableInfoWidget = this.knowBeforeBookWidget;
            if (lXExpandableInfoWidget != null) {
                return lXExpandableInfoWidget;
            }
            Intrinsics.m123828w("knowBeforeBookWidget");
            return null;
        }

        @NotNull
        public final C57500h getLxCarouselViewModelFactory() {
            C57500h c57500h = this.lxCarouselViewModelFactory;
            if (c57500h != null) {
                return c57500h;
            }
            Intrinsics.m123828w("lxCarouselViewModelFactory");
            return null;
        }

        @NotNull
        public final C77779b getLxFaqViewModelFactory() {
            C77779b c77779b = this.lxFaqViewModelFactory;
            if (c77779b != null) {
                return c77779b;
            }
            Intrinsics.m123828w("lxFaqViewModelFactory");
            return null;
        }

        @NotNull
        public final C77827b getLxReviewsViewModelFactory() {
            C77827b c77827b = this.lxReviewsViewModelFactory;
            if (c77827b != null) {
                return c77827b;
            }
            Intrinsics.m123828w("lxReviewsViewModelFactory");
            return null;
        }

        @NotNull
        public final ViewStub getMapWidgetViewStub() {
            return (ViewStub) this.mapWidgetViewStub.getValue(this, $$delegatedProperties[11]);
        }

        @NotNull
        public final EGDSSkeleton getOfferComponentLoadingView() {
            return (EGDSSkeleton) this.offerComponentLoadingView.getValue(this, $$delegatedProperties[22]);
        }

        @NotNull
        public final TextView getOffersComponentErrorView() {
            return (TextView) this.offersComponentErrorView.getValue(this, $$delegatedProperties[18]);
        }

        @NotNull
        public final RecyclerView getOffersComponentRecyclerView() {
            return (RecyclerView) this.offersComponentRecyclerView.getValue(this, $$delegatedProperties[17]);
        }

        @NotNull
        public final ComposeView getOneKeyBanner() {
            return (ComposeView) this.oneKeyBanner.getValue(this, $$delegatedProperties[21]);
        }

        @NotNull
        public final ComposeView getOneKeyMessagingCard() {
            return (ComposeView) this.oneKeyMessagingCard.getValue(this, $$delegatedProperties[19]);
        }

        @NotNull
        public final LXPriceWidget getPriceWidget() {
            return (LXPriceWidget) this.priceWidget.getValue(this, $$delegatedProperties[4]);
        }

        @NotNull
        public final ComposeView getRecommendationCarousalComposeWidget() {
            return (ComposeView) this.recommendationCarousalComposeWidget.getValue(this, $$delegatedProperties[23]);
        }

        @NotNull
        public final ComposeView getReviewComposeWidget() {
            return (ComposeView) this.reviewComposeWidget.getValue(this, $$delegatedProperties[7]);
        }

        @NotNull
        public final LXReviewWidget getReviewWidget() {
            return (LXReviewWidget) this.reviewWidget.getValue(this, $$delegatedProperties[5]);
        }

        @NotNull
        public final ComposeView getSearchLoader() {
            return (ComposeView) this.searchLoader.getValue(this, $$delegatedProperties[25]);
        }

        @NotNull
        public final LXInfositeContentWidgetViewModel getViewModel() {
            return (LXInfositeContentWidgetViewModel) this.viewModel.getValue(this, $$delegatedProperties[26]);
        }

        public final void interactionCall(@NotNull AbstractC60047a compactCardInteraction, @NotNull LXInfositeParams lxInfositeParams) {
            String webUrl;
            AbstractC46506w0<String> abstractC46506w0M149176e;
            AbstractC46506w0<String> abstractC46506w0M149175d;
            Intrinsics.checkNotNullParameter(compactCardInteraction, "compactCardInteraction");
            Intrinsics.checkNotNullParameter(lxInfositeParams, "lxInfositeParams");
            String strM146515a = null;
            if (!(compactCardInteraction instanceof AbstractC60047a.a)) {
                if (compactCardInteraction instanceof AbstractC60047a.g) {
                    getViewModel().getTripsViewDataHandler().handle(this, null, ((AbstractC60047a.g) compactCardInteraction).getTripsViewData());
                    launchTrips();
                    return;
                }
                if (compactCardInteraction instanceof AbstractC60047a.f) {
                    getSearchLoader().setVisibility(((AbstractC60047a.f) compactCardInteraction).getIsLoading() ? 0 : 8);
                    showLoader();
                    return;
                } else {
                    if (!(compactCardInteraction instanceof AbstractC60047a.e) || (webUrl = ((AbstractC60047a.e) compactCardInteraction).getWebUrl()) == null) {
                        return;
                    }
                    ChromeTabsHelper chromeTabsHelper = new ChromeTabsHelper(webUrl);
                    this.chromeTabsHelper = chromeTabsHelper;
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    chromeTabsHelper.showInfoInChromeTab(context);
                    return;
                }
            }
            String activityId = ((AbstractC60047a.a) compactCardInteraction).getActivityId();
            if (activityId == null) {
                activityId = "";
            }
            String str = activityId;
            LXUtils lXUtils = LXUtils.INSTANCE;
            ActivityDateRangeInput activityDateRangeInput = lxInfositeParams.getActivityDateRangeInput();
            LocalDate localDate = lXUtils.toLocalDate(activityDateRangeInput != null ? activityDateRangeInput.getStartDate() : null);
            if (localDate == null) {
                localDate = LocalDate.now();
            }
            LocalDate localDate2 = localDate;
            Intrinsics.m123812g(localDate2);
            ActivityDateRangeInput activityDateRangeInput2 = lxInfositeParams.getActivityDateRangeInput();
            LocalDate localDate3 = lXUtils.toLocalDate(activityDateRangeInput2 != null ? activityDateRangeInput2.getEndDate() : null);
            if (localDate3 == null) {
                localDate3 = LocalDate.now();
            }
            LocalDate localDate4 = localDate3;
            Intrinsics.m123812g(localDate4);
            ActivityDestinationInput activityDestinationInput = lxInfositeParams.getActivityDestinationInput();
            String strM146515a2 = (activityDestinationInput == null || (abstractC46506w0M149175d = activityDestinationInput.m149175d()) == null) ? null : abstractC46506w0M149175d.m146515a();
            ActivityDestinationInput activityDestinationInput2 = lxInfositeParams.getActivityDestinationInput();
            if (activityDestinationInput2 != null && (abstractC46506w0M149176e = activityDestinationInput2.m149176e()) != null) {
                strM146515a = abstractC46506w0M149176e.m146515a();
            }
            LXInfositeParcelableParams lXInfositeParcelableParams = new LXInfositeParcelableParams(str, false, strM146515a2, strM146515a, null, null, localDate2, localDate4, 50, null);
            LXNavigator navigator = getViewModel().getLxDependencySource().getNavigator();
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            LXNavigator.DefaultImpls.goToLXInfosite$default(navigator, context2, lXInfositeParcelableParams, false, 4, null);
        }

        public final void isDateRangeWidgetInitialized() {
            if (this.dateRangeWidget == null && (getDateRangeWidgetViewStub().getParent() instanceof ViewGroup)) {
                View viewInflate = getDateRangeWidgetViewStub().inflate();
                Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.lx.infosite.date.view.LXDateRangeWidget");
                setDateRangeWidget((LXDateRangeWidget) viewInflate);
            }
        }

        @Override // com.expedia.bookings.androidcommon.recycler.RecyclerGallery.GalleryItemListener
        public void onGalleryItemClicked(int position, Object item) {
            getViewModel().trackLinkLXGalleryOpenImage();
            getViewModel().getCurrentGalleryItemPositionStream().onNext(Integer.valueOf(position));
        }

        @Override // com.expedia.bookings.androidcommon.recycler.RecyclerGallery.GalleryItemScrollListener
        public void onGalleryItemScrolled(int position) {
            getViewModel().trackLXGalleryImageScroll(position);
        }

        @Override // com.expedia.bookings.androidcommon.recycler.RecyclerGallery.IImageViewBitmapLoadedListener
        public void onImageViewBitmapLoaded(int index) {
            updateGalleryChildrenHeights(index);
        }

        public final void setChromeTabsHelper(ChromeTabsHelper chromeTabsHelper) {
            this.chromeTabsHelper = chromeTabsHelper;
        }

        public final void setDateRangeWidget(@NotNull LXDateRangeWidget lXDateRangeWidget) {
            Intrinsics.checkNotNullParameter(lXDateRangeWidget, "<set-?>");
            this.dateRangeWidget = lXDateRangeWidget;
        }

        public final void setExclusionsWidget(@NotNull LXExpandableInfoWidget lXExpandableInfoWidget) {
            Intrinsics.checkNotNullParameter(lXExpandableInfoWidget, "<set-?>");
            this.exclusionsWidget = lXExpandableInfoWidget;
        }

        public final void setInclusionsWidget(@NotNull LXExpandableInfoWidget lXExpandableInfoWidget) {
            Intrinsics.checkNotNullParameter(lXExpandableInfoWidget, "<set-?>");
            this.inclusionsWidget = lXExpandableInfoWidget;
        }

        public final void setKnowBeforeBookWidget(@NotNull LXExpandableInfoWidget lXExpandableInfoWidget) {
            Intrinsics.checkNotNullParameter(lXExpandableInfoWidget, "<set-?>");
            this.knowBeforeBookWidget = lXExpandableInfoWidget;
        }

        public final void setLxCarouselViewModelFactory(@NotNull C57500h c57500h) {
            Intrinsics.checkNotNullParameter(c57500h, "<set-?>");
            this.lxCarouselViewModelFactory = c57500h;
        }

        public final void setLxFaqViewModelFactory(@NotNull C77779b c77779b) {
            Intrinsics.checkNotNullParameter(c77779b, "<set-?>");
            this.lxFaqViewModelFactory = c77779b;
        }

        public final void setLxReviewsViewModelFactory(@NotNull C77827b c77827b) {
            Intrinsics.checkNotNullParameter(c77827b, "<set-?>");
            this.lxReviewsViewModelFactory = c77827b;
        }

        public final void setViewModel(@NotNull LXInfositeContentWidgetViewModel lXInfositeContentWidgetViewModel) {
            Intrinsics.checkNotNullParameter(lXInfositeContentWidgetViewModel, "<set-?>");
            this.viewModel.setValue(this, $$delegatedProperties[26], lXInfositeContentWidgetViewModel);
        }

        public final void showLoader() {
            getSearchLoader().setContent(ComposableSingletons$LXInfositeContentWidgetKt.INSTANCE.m280015getLambda2$lx_release());
        }

        public final void startActivityByDeepLink$lx_release(String link) {
            if (link != null) {
                LXNavigator navigator = getViewModel().getLxDependencySource().getNavigator();
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                navigator.startActivityFromDeepLink(context, link);
            }
        }

        public static /* synthetic */ void getPriceWidget$annotations() {
        }
    }

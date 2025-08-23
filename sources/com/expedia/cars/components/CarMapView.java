package com.expedia.cars.components;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.android.maps.api.ActionOnMapClick;
import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.CameraMoveReason;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.EGMap;
import com.expedia.android.maps.api.EGMapCameraMoveStartedListener;
import com.expedia.android.maps.api.EGMapClickedListener;
import com.expedia.android.maps.api.EGMapFeatureClickedListener;
import com.expedia.android.maps.api.EGMapZoomChangeListener;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MapIdentifiable;
import com.expedia.android.maps.api.MarkerFactory;
import com.expedia.android.maps.api.PushDataAction;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.android.maps.api.configuration.EGMapFeatureConfiguration;
import com.expedia.android.maps.api.configuration.EGMapGesturesConfiguration;
import com.expedia.android.maps.api.configuration.EGMapStyleConfiguration;
import com.expedia.android.maps.extensions.gestures.GesturesExtensionKt;
import com.expedia.android.maps.extensions.style.StyleExtensionKt;
import com.expedia.android.maps.presenter.EGMapEvent;
import com.expedia.android.maps.view.EGMapView;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import com.expedia.bookings.utils.CollectionUtils;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.PermissionsUtils;
import com.expedia.cars.C13193R;
import com.expedia.cars.components.CarMapView;
import com.expedia.cars.data.details.Action;
import com.expedia.cars.data.details.CarDetailsCardMapMarker;
import com.expedia.cars.data.details.CarDetailsMap;
import com.expedia.cars.data.details.CarDetailsMapLocationCard;
import com.expedia.cars.data.details.Coordinates;
import com.expedia.cars.map.CarDetailsDataMapFactory;
import com.expedia.cars.map.CarMarkerFactory;
import com.expedia.cars.map.CarPopupFactory;
import com.expedia.cars.search.CarSearchResultsEvent;
import com.expedia.cars.utils.MapFilterPill;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.C41080w;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import md0.EnumC48914kw;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import tl.CarAction;
import tl.CarAnalytics;
import tl.CarMap;
import tl.CarMapItemCard;
import tl.CarMapMarker;
import tl.CarPriceInfo;
import tl.CoordinateObject;
import tl.OfferPriceSummary;

/* compiled from: CarMapView.kt */
@Metadata(m122959d1 = {"\u0000\u008c\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001:\u0002Ñ\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u000b2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0014\u0010\rJ\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0017Js\u0010&\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00192\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u000b0\u001a2\u001a\u0010 \u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000b0\u001d2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000b0\u001a2\b\b\u0002\u0010#\u001a\u00020!2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0$¢\u0006\u0004\b&\u0010'J\u001d\u0010*\u001a\u00020\u000b2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\bH\u0007¢\u0006\u0004\b*\u0010\rJk\u00101\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0014\u0010,\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010+\u0012\u0004\u0012\u00020\u000b0\u001a2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u000b0\u001a2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000b0\u001a2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u000b0\u001aH\u0016¢\u0006\u0004\b1\u00102J\u0019\u00105\u001a\u00020\u000b2\b\u00104\u001a\u0004\u0018\u000103H\u0007¢\u0006\u0004\b5\u00106J\u0015\u00108\u001a\u00020\u000b2\u0006\u00107\u001a\u00020!¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\u001f¢\u0006\u0004\b:\u0010;J\u0019\u0010>\u001a\u00020\u000b2\b\u0010=\u001a\u0004\u0018\u00010<H\u0007¢\u0006\u0004\b>\u0010?J\u000f\u0010>\u001a\u00020\u000bH\u0007¢\u0006\u0004\b>\u0010@J\u000f\u0010A\u001a\u00020\u000bH\u0007¢\u0006\u0004\bA\u0010@J\r\u0010B\u001a\u00020\u000b¢\u0006\u0004\bB\u0010@J\r\u0010C\u001a\u00020\u000b¢\u0006\u0004\bC\u0010@J\r\u0010D\u001a\u00020\u000b¢\u0006\u0004\bD\u0010@J\r\u0010E\u001a\u00020\u000b¢\u0006\u0004\bE\u0010@J\u0015\u0010G\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\t¢\u0006\u0004\bG\u0010HJ\r\u0010I\u001a\u00020\u000b¢\u0006\u0004\bI\u0010@J#\u0010J\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\bH\u0007¢\u0006\u0004\bJ\u0010KJ\u0019\u0010N\u001a\u00020-2\b\u0010M\u001a\u0004\u0018\u00010LH\u0007¢\u0006\u0004\bN\u0010OJ9\u0010V\u001a\u00020\t2\u0006\u0010P\u001a\u00020\u00122\u0006\u0010Q\u001a\u00020-2\b\b\u0002\u0010R\u001a\u00020-2\u0006\u0010S\u001a\u00020-2\u0006\u0010U\u001a\u00020TH\u0007¢\u0006\u0004\bV\u0010WJ\u0017\u0010Y\u001a\u00020X2\u0006\u0010U\u001a\u00020TH\u0007¢\u0006\u0004\bY\u0010ZJ\u001d\u0010\\\u001a\b\u0012\u0004\u0012\u00020-0[2\u0006\u0010U\u001a\u00020TH\u0007¢\u0006\u0004\b\\\u0010]J\u0015\u0010`\u001a\u00020\u000b2\u0006\u0010_\u001a\u00020^¢\u0006\u0004\b`\u0010aR\u001b\u0010e\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010\u0017R\u001b\u0010h\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bf\u0010c\u001a\u0004\bg\u0010\u0017R\u001b\u0010m\u001a\u00020i8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bj\u0010c\u001a\u0004\bk\u0010lR\u001b\u0010s\u001a\u00020n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010rR!\u0010y\u001a\u00020t8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\bu\u0010p\u0012\u0004\bx\u0010@\u001a\u0004\bv\u0010wR!\u0010\u007f\u001a\u00020z8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b{\u0010p\u0012\u0004\b~\u0010@\u001a\u0004\b|\u0010}R/\u0010=\u001a\u0004\u0018\u00010<8\u0006@\u0006X\u0087\u000e¢\u0006\u001d\n\u0005\b=\u0010\u0080\u0001\u0012\u0005\b\u0084\u0001\u0010@\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0005\b\u0083\u0001\u0010?R3\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0085\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u001f\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u0012\u0005\b\u008c\u0001\u0010@\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0018\u0010\u008e\u0001\u001a\u00030\u008d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001a\u0010\u0090\u0001\u001a\u00030\u008d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u008f\u0001R\u0019\u0010\u0091\u0001\u001a\u00020^8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0019\u0010\u0093\u0001\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R-\u0010\n\u001a\t\u0012\u0004\u0012\u00020\t0\u0095\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\n\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0005\b\u0099\u0001\u0010\rRH\u0010\u009c\u0001\u001a$\u0012\u0004\u0012\u00020-\u0012\u0006\u0012\u0004\u0018\u00010<0\u009a\u0001j\u0011\u0012\u0004\u0012\u00020-\u0012\u0006\u0012\u0004\u0018\u00010<`\u009b\u00018\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u0012\u0005\b \u0001\u0010@\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001RH\u0010¡\u0001\u001a$\u0012\u0004\u0012\u00020-\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u009a\u0001j\u0011\u0012\u0004\u0012\u00020-\u0012\u0006\u0012\u0004\u0018\u00010\u001e`\u009b\u00018\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b¡\u0001\u0010\u009d\u0001\u0012\u0005\b£\u0001\u0010@\u001a\u0006\b¢\u0001\u0010\u009f\u0001R:\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u000b0\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\b\u001c\u0010¤\u0001\u0012\u0005\b©\u0001\u0010@\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001RB\u0010 \u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000b0\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\b \u0010ª\u0001\u0012\u0005\b¯\u0001\u0010@\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R:\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000b0\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\b\"\u0010¤\u0001\u0012\u0005\b²\u0001\u0010@\u001a\u0006\b°\u0001\u0010¦\u0001\"\u0006\b±\u0001\u0010¨\u0001R4\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0$8\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\b%\u0010³\u0001\u0012\u0005\b¸\u0001\u0010@\u001a\u0006\b´\u0001\u0010µ\u0001\"\u0006\b¶\u0001\u0010·\u0001R:\u0010.\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u000b0\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\b.\u0010¤\u0001\u0012\u0005\b»\u0001\u0010@\u001a\u0006\b¹\u0001\u0010¦\u0001\"\u0006\bº\u0001\u0010¨\u0001R<\u0010,\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010+\u0012\u0004\u0012\u00020\u000b0\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\b,\u0010¤\u0001\u0012\u0005\b¾\u0001\u0010@\u001a\u0006\b¼\u0001\u0010¦\u0001\"\u0006\b½\u0001\u0010¨\u0001R2\u0010¿\u0001\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0087\u000e¢\u0006\u001f\n\u0006\b¿\u0001\u0010À\u0001\u0012\u0005\bÅ\u0001\u0010@\u001a\u0006\bÁ\u0001\u0010Â\u0001\"\u0006\bÃ\u0001\u0010Ä\u0001R:\u00100\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u000b0\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\b0\u0010¤\u0001\u0012\u0005\bÈ\u0001\u0010@\u001a\u0006\bÆ\u0001\u0010¦\u0001\"\u0006\bÇ\u0001\u0010¨\u0001R,\u0010Ê\u0001\u001a\u0005\u0018\u00010É\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÊ\u0001\u0010Ë\u0001\u001a\u0006\bÌ\u0001\u0010Í\u0001\"\u0006\bÎ\u0001\u0010Ï\u0001R\u0017\u0010#\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b#\u0010Ð\u0001¨\u0006Ò\u0001"}, m122960d2 = {"Lcom/expedia/cars/components/CarMapView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "Lcom/expedia/android/maps/api/MapFeature;", "mapFeatures", "", "setMarkersInMap", "(Ljava/util/List;)V", "Lcom/expedia/cars/data/details/CarDetailsMap;", "mapData", "centerAndZoomMap", "(Lcom/expedia/cars/data/details/CarDetailsMap;)V", "Lcom/google/android/gms/maps/model/LatLng;", "listOfPositions", "updateCameraPosition", "Lcom/expedia/android/maps/api/MarkerFactory;", "getRequiredCarMarkerFactory", "()Lcom/expedia/android/maps/api/MarkerFactory;", "getRequiredCarDetailsMarkerFactory", "Ltl/n1;", "Lkotlin/Function1;", "Lcom/expedia/cars/search/CarSearchResultsEvent;", "action", "Lkotlin/Function2;", "Ltl/a;", "Lcom/expedia/cars/components/CarMapView$CardState;", "markerTouchAction", "", "zoomChange", "isCaliforniaPriceEnabled", "Lkotlin/Function0;", "onMapInitialisedDone", "initializeMapData", "(Ltl/n1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function0;)V", "Ltl/n1$e;", "markers", "initializeMapWithMarkers", "Ltl/j;", "analyticsAction", "", "getDirectionAction", "Lcom/expedia/android/maps/api/CameraMoveReason;", "cameraMoveStartedListener", "initializeDetailsMapData", "(Lcom/expedia/cars/data/details/CarDetailsMap;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/expedia/cars/data/details/CarDetailsCardMapMarker;", "marker", "initializeDetailsMapWithMarkers", "(Lcom/expedia/cars/data/details/CarDetailsCardMapMarker;)V", "state", "updateProgress", "(Z)V", "getCardState", "()Lcom/expedia/cars/components/CarMapView$CardState;", "Ltl/u1;", "selectedMapFeature", "updateFooterCard", "(Ltl/u1;)V", "()V", "setupEGMap", "setupEGMapForDetailsPage", "resetMapPin", "highlightMapPin", "hideFooterIfVisible", "mapFeature", "onMapFeatureClick", "(Lcom/expedia/android/maps/api/MapFeature;)V", "onMapLocationClick", "getMarkers", "(Ljava/util/List;)Ljava/util/List;", "Ltl/t4;", "carPriceInfo", "getFormattedPrice", "(Ltl/t4;)Ljava/lang/String;", "latLng", "id", "name", AppsFlyerConstants.PRICE, "Lmd0/kw;", "carMapMarkerType", "getMarker", "(Lcom/google/android/gms/maps/model/LatLng;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/kw;)Lcom/expedia/android/maps/api/MapFeature;", "Lcom/expedia/android/maps/api/MapFeature$Type;", "mapFeatureType", "(Lmd0/kw;)Lcom/expedia/android/maps/api/MapFeature$Type;", "", "mapQualifierType", "(Lmd0/kw;)Ljava/util/Set;", "", "zoomLevel", "setMinZoomLevel", "(F)V", "carMarkerFactory$delegate", "Lkotlin/Lazy;", "getCarMarkerFactory", "carMarkerFactory", "carDetailsMarkerFactory$delegate", "getCarDetailsMarkerFactory", "carDetailsMarkerFactory", "Lcom/expedia/cars/map/CarPopupFactory;", "carPopupFactory$delegate", "getCarPopupFactory", "()Lcom/expedia/cars/map/CarPopupFactory;", "carPopupFactory", "Lcom/expedia/android/maps/view/EGMapView;", "egMapView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getEgMapView", "()Lcom/expedia/android/maps/view/EGMapView;", "egMapView", "Landroidx/compose/ui/platform/ComposeView;", "footerView$delegate", "getFooterView", "()Landroidx/compose/ui/platform/ComposeView;", "getFooterView$annotations", "footerView", "Landroid/view/View;", "mapLoader$delegate", "getMapLoader", "()Landroid/view/View;", "getMapLoader$annotations", "mapLoader", "Ltl/u1;", "getSelectedMapFeature", "()Ltl/u1;", "setSelectedMapFeature", "getSelectedMapFeature$annotations", "Lcom/expedia/cars/data/details/CarDetailsMapLocationCard;", "selectedMapLocationCard", "Lcom/expedia/cars/data/details/CarDetailsMapLocationCard;", "getSelectedMapLocationCard", "()Lcom/expedia/cars/data/details/CarDetailsMapLocationCard;", "setSelectedMapLocationCard", "(Lcom/expedia/cars/data/details/CarDetailsMapLocationCard;)V", "getSelectedMapLocationCard$annotations", "", "mapPadding", "I", "listHashCode", "defaultZoomLevel", "F", "cardState", "Lcom/expedia/cars/components/CarMapView$CardState;", "", "Ljava/util/List;", "getMapFeatures", "()Ljava/util/List;", "setMapFeatures", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "vendorDetailMap", "Ljava/util/HashMap;", "getVendorDetailMap", "()Ljava/util/HashMap;", "getVendorDetailMap$annotations", "vendorMarkerMap", "getVendorMarkerMap", "getVendorMarkerMap$annotations", "Lkotlin/jvm/functions/Function1;", "getAction", "()Lkotlin/jvm/functions/Function1;", "setAction", "(Lkotlin/jvm/functions/Function1;)V", "getAction$annotations", "Lkotlin/jvm/functions/Function2;", "getMarkerTouchAction", "()Lkotlin/jvm/functions/Function2;", "setMarkerTouchAction", "(Lkotlin/jvm/functions/Function2;)V", "getMarkerTouchAction$annotations", "getZoomChange", "setZoomChange", "getZoomChange$annotations", "Lkotlin/jvm/functions/Function0;", "getOnMapInitialisedDone", "()Lkotlin/jvm/functions/Function0;", "setOnMapInitialisedDone", "(Lkotlin/jvm/functions/Function0;)V", "getOnMapInitialisedDone$annotations", "getGetDirectionAction", "setGetDirectionAction", "getGetDirectionAction$annotations", "getAnalyticsAction", "setAnalyticsAction", "getAnalyticsAction$annotations", "analytics", "Ltl/j;", "getAnalytics", "()Ltl/j;", "setAnalytics", "(Ltl/j;)V", "getAnalytics$annotations", "getCameraMoveStartedListener", "setCameraMoveStartedListener", "getCameraMoveStartedListener$annotations", "Lcom/expedia/android/maps/api/EGMap;", "egMap", "Lcom/expedia/android/maps/api/EGMap;", "getEgMap", "()Lcom/expedia/android/maps/api/EGMap;", "setEgMap", "(Lcom/expedia/android/maps/api/EGMap;)V", "Z", "CardState", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public class CarMapView extends ConstraintLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(CarMapView.class, "egMapView", "getEgMapView()Lcom/expedia/android/maps/view/EGMapView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarMapView.class, "footerView", "getFooterView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarMapView.class, "mapLoader", "getMapLoader()Landroid/view/View;", 0))};
    public static final int $stable = 8;

    @NotNull
    private Function1<? super CarSearchResultsEvent, Unit> action;
    private CarAnalytics analytics;

    @NotNull
    private Function1<? super CarAnalytics, Unit> analyticsAction;

    @NotNull
    private Function1<? super CameraMoveReason, Unit> cameraMoveStartedListener;

    /* renamed from: carDetailsMarkerFactory$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy carDetailsMarkerFactory;

    /* renamed from: carMarkerFactory$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy carMarkerFactory;

    /* renamed from: carPopupFactory$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy carPopupFactory;

    @NotNull
    private CardState cardState;
    private float defaultZoomLevel;
    private EGMap egMap;

    /* renamed from: egMapView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty egMapView;

    /* renamed from: footerView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty footerView;

    @NotNull
    private Function1<? super String, Unit> getDirectionAction;
    private boolean isCaliforniaPriceEnabled;
    private int listHashCode;

    @NotNull
    private List<MapFeature> mapFeatures;

    /* renamed from: mapLoader$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty mapLoader;
    private final int mapPadding;

    @NotNull
    private Function2<? super CarAction, ? super CardState, Unit> markerTouchAction;

    @NotNull
    private Function0<Unit> onMapInitialisedDone;
    private CarMapItemCard selectedMapFeature;
    private CarDetailsMapLocationCard selectedMapLocationCard;

    @NotNull
    private final HashMap<String, CarMapItemCard> vendorDetailMap;

    @NotNull
    private final HashMap<String, CarAction> vendorMarkerMap;

    @NotNull
    private Function1<? super Boolean, Unit> zoomChange;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: CarMapView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/cars/components/CarMapView$CardState;", "", "<init>", "(Ljava/lang/String;I)V", "CLOSED", "ITEM_CARD", "SEARCH_CARD", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class CardState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CardState[] $VALUES;
        public static final CardState CLOSED = new CardState("CLOSED", 0);
        public static final CardState ITEM_CARD = new CardState("ITEM_CARD", 1);
        public static final CardState SEARCH_CARD = new CardState("SEARCH_CARD", 2);

        private static final /* synthetic */ CardState[] $values() {
            return new CardState[]{CLOSED, ITEM_CARD, SEARCH_CARD};
        }

        static {
            CardState[] cardStateArr$values = $values();
            $VALUES = cardStateArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(cardStateArr$values);
        }

        private CardState(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<CardState> getEntries() {
            return $ENTRIES;
        }

        public static CardState valueOf(String str) {
            return (CardState) Enum.valueOf(CardState.class, str);
        }

        public static CardState[] values() {
            return (CardState[]) $VALUES.clone();
        }
    }

    /* compiled from: CarMapView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.components.CarMapView$updateFooterCard$1 */
    public static final class C132081 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ CarMapItemCard $selectedMapFeature;
        final /* synthetic */ CarMapView this$0;

        public C132081(CarMapItemCard c73145u1, CarMapView carMapView) {
            this.$selectedMapFeature = c73145u1;
            this.this$0 = carMapView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(CarMapView carMapView, CarSearchResultsEvent it) {
            Intrinsics.checkNotNullParameter(it, "it");
            carMapView.getAction().invoke(it);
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
                C3049b.m12472S(-1311600575, i14, -1, "com.expedia.cars.components.CarMapView.updateFooterCard.<anonymous> (CarMapView.kt:284)");
            }
            CarMapItemCard c73145u1 = this.$selectedMapFeature;
            if (c73145u1 != null) {
                final CarMapView carMapView = this.this$0;
                boolean z14 = carMapView.isCaliforniaPriceEnabled;
                interfaceC3048a.mo12271u(104727829);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(carMapView);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.cars.components.k1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CarMapView.C132081.invoke$lambda$2$lambda$1$lambda$0(carMapView, (CarSearchResultsEvent) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                CarMapFooterKt.CarMapFooter(c73145u1, z14, (Function1) objMo12199O, interfaceC3048a, CarMapItemCard.f295267h, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: CarMapView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.components.CarMapView$updateFooterCard$3 */
    public static final class C132093 implements Function2<InterfaceC3048a, Integer, Unit> {
        public C132093() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(CarMapView carMapView) {
            carMapView.resetMapPin();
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
                C3049b.m12472S(-2119093172, i14, -1, "com.expedia.cars.components.CarMapView.updateFooterCard.<anonymous> (CarMapView.kt:303)");
            }
            if (CarMapView.this.getSelectedMapLocationCard() != null) {
                final CarMapView carMapView = CarMapView.this;
                carMapView.getAnalyticsAction().invoke(carMapView.getAnalytics());
                CarDetailsMapLocationCard selectedMapLocationCard = carMapView.getSelectedMapLocationCard();
                Function1<CarAnalytics, Unit> analyticsAction = carMapView.getAnalyticsAction();
                Function1<String, Unit> getDirectionAction = carMapView.getGetDirectionAction();
                interfaceC3048a.mo12271u(104751136);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(carMapView);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.cars.components.l1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CarMapView.C132093.invoke$lambda$2$lambda$1$lambda$0(carMapView);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                CarDetailsMapFooterKt.CarDetailsMapFooter(selectedMapLocationCard, analyticsAction, getDirectionAction, (Function0) objMo12199O, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public /* synthetic */ CarMapView(Context context, AttributeSet attributeSet, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i14 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit action$lambda$3(CarSearchResultsEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit analyticsAction$lambda$8(CarAnalytics carAnalytics) {
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit cameraMoveStartedListener$lambda$9(CameraMoveReason it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CarPopupFactory carPopupFactory_delegate$lambda$2() {
        return new CarPopupFactory();
    }

    private final void centerAndZoomMap(CarDetailsMap mapData) {
        Coordinates center;
        Double latitude;
        if (mapData == null || (center = mapData.getCenter()) == null || (latitude = center.getLatitude()) == null) {
            return;
        }
        double dDoubleValue = latitude.doubleValue();
        Double longitude = mapData.getCenter().getLongitude();
        if (longitude != null) {
            double dDoubleValue2 = longitude.doubleValue();
            Integer zoomLevel = mapData.getZoomLevel();
            if (zoomLevel != null) {
                float fIntValue = zoomLevel.intValue();
                EGMap eGMap = this.egMap;
                if (eGMap != null) {
                    EGMap.DefaultImpls.centerAndZoomMap$default(eGMap, new EGLatLng(dDoubleValue, dDoubleValue2), Float.valueOf(Math.max(14.0f, fIntValue)), (Float) null, (Float) null, Boolean.TRUE, (Integer) null, 44, (Object) null);
                }
            }
        }
    }

    private final MarkerFactory getCarDetailsMarkerFactory() {
        return (MarkerFactory) this.carDetailsMarkerFactory.getValue();
    }

    private final MarkerFactory getCarMarkerFactory() {
        return (MarkerFactory) this.carMarkerFactory.getValue();
    }

    private final CarPopupFactory getCarPopupFactory() {
        return (CarPopupFactory) this.carPopupFactory.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getDirectionAction$lambda$7(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EGMapView getEgMapView() {
        return (EGMapView) this.egMapView.getValue(this, $$delegatedProperties[0]);
    }

    public static /* synthetic */ MapFeature getMarker$default(CarMapView carMapView, LatLng latLng, String str, String str2, String str3, EnumC48914kw enumC48914kw, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMarker");
        }
        if ((i14 & 4) != 0) {
            str2 = "";
        }
        return carMapView.getMarker(latLng, str, str2, str3, enumC48914kw);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initializeDetailsMapData$lambda$16(CarMapView carMapView, CarDetailsMap carDetailsMap) {
        carMapView.selectedMapFeature = null;
        carMapView.updateProgress(false);
        carMapView.hideFooterIfVisible();
        carMapView.getEgMapView().getViewTreeObserver().dispatchOnGlobalLayout();
        carMapView.onMapInitialisedDone.invoke();
        carMapView.centerAndZoomMap(carDetailsMap);
    }

    public static /* synthetic */ void initializeMapData$default(CarMapView carMapView, CarMap carMap, Function1 function1, Function2 function2, Function1 function12, boolean z14, Function0 function0, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initializeMapData");
        }
        if ((i14 & 16) != 0) {
            z14 = false;
        }
        carMapView.initializeMapData(carMap, function1, function2, function12, z14, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initializeMapData$lambda$11(CarMapView carMapView, Function0 function0) {
        carMapView.selectedMapFeature = null;
        carMapView.updateProgress(false);
        carMapView.hideFooterIfVisible();
        carMapView.getEgMapView().getViewTreeObserver().dispatchOnGlobalLayout();
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit markerTouchAction$lambda$4(CarAction carAction, CardState cardState) {
        Intrinsics.checkNotNullParameter(cardState, "<unused var>");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMapFeatureClick$lambda$28(CarMapView carMapView, MapFeature mapFeature) {
        CardState cardState;
        carMapView.updateFooterCard(carMapView.selectedMapFeature);
        CarAction carAction = carMapView.vendorMarkerMap.get(mapFeature.getId());
        if (carAction != null) {
            CarMapItemCard c73145u1 = carMapView.selectedMapFeature;
            if ((c73145u1 != null ? c73145u1.getOnCarMapPickupLocationCard() : null) != null) {
                cardState = CardState.ITEM_CARD;
            } else {
                CarMapItemCard c73145u12 = carMapView.selectedMapFeature;
                cardState = (c73145u12 != null ? c73145u12.getOnCarMapSearchLocationCard() : null) != null ? CardState.SEARCH_CARD : CardState.CLOSED;
            }
            carMapView.cardState = cardState;
            carMapView.markerTouchAction.invoke(carAction, cardState);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMapLocationClick$lambda$29(CarMapView carMapView) {
        carMapView.updateFooterCard();
        CardState cardState = CardState.ITEM_CARD;
        carMapView.cardState = cardState;
        carMapView.markerTouchAction.invoke(null, cardState);
    }

    private final void setMarkersInMap(List<MapFeature> mapFeatures) {
        EGMap eGMap = this.egMap;
        if (eGMap != null) {
            eGMap.sendEventToView(EGMapEvent.ClearFeatureData.INSTANCE);
        }
        EGMap eGMap2 = this.egMap;
        if (eGMap2 != null) {
            EGMap.DefaultImpls.pushFeatureData$default(eGMap2, mapFeatures, PushDataAction.REPLACE, false, false, 8, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupEGMap$lambda$21$lambda$20(CarMapView carMapView, float f14) {
        carMapView.zoomChange.invoke(Boolean.valueOf(f14 > carMapView.defaultZoomLevel));
        carMapView.defaultZoomLevel = f14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupEGMapForDetailsPage$lambda$25$lambda$22(CarMapView carMapView, MapFeature it) {
        Intrinsics.checkNotNullParameter(it, "it");
        carMapView.onMapLocationClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupEGMapForDetailsPage$lambda$25$lambda$23(CarMapView carMapView, EGLatLng it) {
        Intrinsics.checkNotNullParameter(it, "it");
        carMapView.resetMapPin();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupEGMapForDetailsPage$lambda$25$lambda$24(CarMapView carMapView, CameraMoveReason it) {
        Intrinsics.checkNotNullParameter(it, "it");
        carMapView.cameraMoveStartedListener.invoke(it);
    }

    private final void updateCameraPosition(List<LatLng> listOfPositions) {
        EGMap eGMap;
        if (CollectionUtils.isNotEmpty(listOfPositions)) {
            this.egMap = getEgMapView().getEGMap();
            if (listOfPositions != null) {
                Bounds.Companion companion = Bounds.INSTANCE;
                List<LatLng> list = listOfPositions;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                for (LatLng latLng : list) {
                    arrayList.add(new EGLatLng(latLng.latitude, latLng.longitude));
                }
                Bounds boundsFromLatLngList = companion.fromLatLngList(arrayList);
                if (boundsFromLatLngList == null || (eGMap = this.egMap) == null) {
                    return;
                }
                EGMap.DefaultImpls.moveCamera$default(eGMap, boundsFromLatLngList, Boolean.TRUE, null, Integer.valueOf(this.mapPadding), 4, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateFooterCard$lambda$18(CarMapView carMapView) {
        EGMap eGMap = carMapView.egMap;
        if (eGMap != null) {
            eGMap.setMapPadding(0, 0, 0, carMapView.getFooterView().getHeight());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateFooterCard$lambda$19(CarMapView carMapView) {
        EGMap eGMap = carMapView.egMap;
        if (eGMap != null) {
            eGMap.setMapPadding(0, 0, 0, carMapView.getFooterView().getHeight());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zoomChange$lambda$5(boolean z14) {
        return Unit.f159932a;
    }

    @NotNull
    public final Function1<CarSearchResultsEvent, Unit> getAction() {
        return this.action;
    }

    public final CarAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final Function1<CarAnalytics, Unit> getAnalyticsAction() {
        return this.analyticsAction;
    }

    @NotNull
    public final Function1<CameraMoveReason, Unit> getCameraMoveStartedListener() {
        return this.cameraMoveStartedListener;
    }

    @NotNull
    public final CardState getCardState() {
        return this.cardState;
    }

    public final EGMap getEgMap() {
        return this.egMap;
    }

    @NotNull
    public final ComposeView getFooterView() {
        return (ComposeView) this.footerView.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final String getFormattedPrice(CarPriceInfo carPriceInfo) {
        String formattedValue;
        return (carPriceInfo == null || (formattedValue = carPriceInfo.getFormattedValue()) == null) ? "" : formattedValue;
    }

    @NotNull
    public final Function1<String, Unit> getGetDirectionAction() {
        return this.getDirectionAction;
    }

    @NotNull
    public final List<MapFeature> getMapFeatures() {
        return this.mapFeatures;
    }

    @NotNull
    public final View getMapLoader() {
        return (View) this.mapLoader.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final MapFeature getMarker(@NotNull LatLng latLng, @NotNull String id4, @NotNull String name, @NotNull String price, @NotNull EnumC48914kw carMapMarkerType) {
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(carMapMarkerType, "carMapMarkerType");
        return new MapFeature(id4, new EGLatLng(latLng.latitude, latLng.longitude), null, MapIdentifiable.Status.Available.INSTANCE, mapQualifierType(carMapMarkerType), MapFeature.Type.PLACE, price, name, null, false, 772, null);
    }

    @NotNull
    public final Function2<CarAction, CardState, Unit> getMarkerTouchAction() {
        return this.markerTouchAction;
    }

    @NotNull
    public final List<MapFeature> getMarkers(@NotNull List<CarMap.Marker> markers) {
        String string;
        CarMapItemCard.PriceSummary gVarM230398d;
        OfferPriceSummary c72939c9M230407a;
        OfferPriceSummary.Total iVarM229715j;
        EnumC48914kw enumC48914kwM229870d;
        CarMapItemCard.PriceSummary gVarM230398d2;
        OfferPriceSummary c72939c9M230407a2;
        OfferPriceSummary.Lead dVarM229709d;
        CarPriceInfo carPriceInfoM229722a;
        CarMapMarker.ItemCard cVarM229869c;
        CarMapItemCard c73145u1M229865a;
        CarMapMarker.Coordinates bVarM229868b;
        Intrinsics.checkNotNullParameter(markers, "markers");
        List<CarMap.Marker> list = markers;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (CarMap.Marker marker : list) {
            CarMapMarker.OnCarItemCardMapMarker dVarM229859a = marker.getCarMapMarker().getOnCarItemCardMapMarker();
            CarPriceInfo carPriceInfoM229732a = null;
            CoordinateObject coordinateObjectM229863a = (dVarM229859a == null || (bVarM229868b = dVarM229859a.getCoordinates()) == null) ? null : bVarM229868b.getCoordinateObject();
            Intrinsics.m123812g(coordinateObjectM229863a);
            LatLng latLng = new LatLng(coordinateObjectM229863a.getLatitude(), coordinateObjectM229863a.getLongitude());
            CarMapMarker.OnCarItemCardMapMarker dVarM229859a2 = marker.getCarMapMarker().getOnCarItemCardMapMarker();
            CarMapItemCard.OnCarMapPickupLocationCard eVarM230378b = (dVarM229859a2 == null || (cVarM229869c = dVarM229859a2.getItemCard()) == null || (c73145u1M229865a = cVarM229869c.getCarMapItemCard()) == null) ? null : c73145u1M229865a.getOnCarMapPickupLocationCard();
            if (eVarM230378b == null || (string = eVarM230378b.getVendorLocationId()) == null) {
                string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            String str = string;
            if (eVarM230378b != null && (gVarM230398d2 = eVarM230378b.getPriceSummary()) != null && (c72939c9M230407a2 = gVarM230398d2.getOfferPriceSummary()) != null && (dVarM229709d = c72939c9M230407a2.getLead()) != null && (carPriceInfoM229722a = dVarM229709d.getCarPriceInfo()) != null) {
                carPriceInfoM229732a = carPriceInfoM229722a;
            } else if (eVarM230378b != null && (gVarM230398d = eVarM230378b.getPriceSummary()) != null && (c72939c9M230407a = gVarM230398d.getOfferPriceSummary()) != null && (iVarM229715j = c72939c9M230407a.getTotal()) != null) {
                carPriceInfoM229732a = iVarM229715j.getCarPriceInfo();
            }
            String formattedPrice = this.getFormattedPrice(carPriceInfoM229732a);
            CarMapMarker.OnCarItemCardMapMarker dVarM229859a3 = marker.getCarMapMarker().getOnCarItemCardMapMarker();
            if (dVarM229859a3 == null || (enumC48914kwM229870d = dVarM229859a3.getType()) == null) {
                enumC48914kwM229870d = EnumC48914kw.f194645g;
            }
            CarMapView carMapView = this;
            arrayList.add(getMarker$default(carMapView, latLng, str, null, formattedPrice, enumC48914kwM229870d, 4, null));
            this = carMapView;
        }
        return arrayList;
    }

    @NotNull
    public final Function0<Unit> getOnMapInitialisedDone() {
        return this.onMapInitialisedDone;
    }

    @NotNull
    public MarkerFactory getRequiredCarDetailsMarkerFactory() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new CarDetailsDataMapFactory(context);
    }

    @NotNull
    public MarkerFactory getRequiredCarMarkerFactory() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new CarMarkerFactory(context);
    }

    public final CarMapItemCard getSelectedMapFeature() {
        return this.selectedMapFeature;
    }

    public final CarDetailsMapLocationCard getSelectedMapLocationCard() {
        return this.selectedMapLocationCard;
    }

    @NotNull
    public final HashMap<String, CarMapItemCard> getVendorDetailMap() {
        return this.vendorDetailMap;
    }

    @NotNull
    public final HashMap<String, CarAction> getVendorMarkerMap() {
        return this.vendorMarkerMap;
    }

    @NotNull
    public final Function1<Boolean, Unit> getZoomChange() {
        return this.zoomChange;
    }

    public final void hideFooterIfVisible() {
        EGMap eGMap = this.egMap;
        if (eGMap != null) {
            eGMap.setMapPadding(0, 0, 0, 0);
        }
        getFooterView().setVisibility(8);
        this.cardState = CardState.CLOSED;
    }

    public final void highlightMapPin() {
        MapFeature mapFeature = (MapFeature) CollectionsKt.firstOrNull(this.mapFeatures);
        if (mapFeature != null) {
            EGMap eGMap = this.egMap;
            if (eGMap != null) {
                EGMap.DefaultImpls.setSelectedMapFeature$default(eGMap, mapFeature, false, null, 6, null);
            }
            onMapLocationClick();
        }
    }

    public void initializeDetailsMapData(final CarDetailsMap mapData, @NotNull Function1<? super CarAnalytics, Unit> analyticsAction, @NotNull Function1<? super String, Unit> getDirectionAction, @NotNull Function1<? super Boolean, Unit> zoomChange, @NotNull Function1<? super CameraMoveReason, Unit> cameraMoveStartedListener) {
        Intrinsics.checkNotNullParameter(analyticsAction, "analyticsAction");
        Intrinsics.checkNotNullParameter(getDirectionAction, "getDirectionAction");
        Intrinsics.checkNotNullParameter(zoomChange, "zoomChange");
        Intrinsics.checkNotNullParameter(cameraMoveStartedListener, "cameraMoveStartedListener");
        if (this.listHashCode != (mapData != null ? mapData.hashCode() : 0)) {
            if (mapData != null) {
                if (getEgMapView().isLaidOut()) {
                    initializeDetailsMapWithMarkers(mapData.getMarker());
                } else {
                    getEgMapView().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.expedia.cars.components.CarMapView$initializeDetailsMapData$1$1
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public void onGlobalLayout() {
                            this.this$0.getEgMapView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                            this.this$0.initializeDetailsMapWithMarkers(mapData.getMarker());
                        }
                    });
                }
            }
            getEgMapView().post(new Runnable() { // from class: com.expedia.cars.components.w0
                @Override // java.lang.Runnable
                public final void run() {
                    CarMapView.initializeDetailsMapData$lambda$16(this.f50796d, mapData);
                }
            });
            this.listHashCode = mapData != null ? mapData.hashCode() : 0;
            this.getDirectionAction = getDirectionAction;
            this.analyticsAction = analyticsAction;
            this.zoomChange = zoomChange;
            this.cameraMoveStartedListener = cameraMoveStartedListener;
        }
    }

    public final void initializeDetailsMapWithMarkers(CarDetailsCardMapMarker marker) {
        if (marker != null) {
            Coordinates coordinates = marker.getCoordinates();
            Double latitude = coordinates != null ? coordinates.getLatitude() : null;
            Intrinsics.m123812g(latitude);
            double dDoubleValue = latitude.doubleValue();
            Coordinates coordinates2 = marker.getCoordinates();
            Double longitude = coordinates2 != null ? coordinates2.getLongitude() : null;
            Intrinsics.m123812g(longitude);
            LatLng latLng = new LatLng(dDoubleValue, longitude.doubleValue());
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            CarDetailsMapLocationCard itemCard = marker.getItemCard();
            MapFeature marker2 = getMarker(latLng, string, String.valueOf(itemCard != null ? itemCard.getVendorName() : null), "", EnumC48914kw.f194645g);
            new Pair(latLng, marker2);
            this.mapFeatures.add(marker2);
            this.selectedMapLocationCard = marker.getItemCard();
            Action action = marker.getAction();
            this.analytics = action != null ? action.getAnalytics() : null;
            setMarkersInMap(this.mapFeatures);
        }
    }

    public final void initializeMapData(final CarMap mapData, @NotNull Function1<? super CarSearchResultsEvent, Unit> action, @NotNull Function2<? super CarAction, ? super CardState, Unit> markerTouchAction, @NotNull Function1<? super Boolean, Unit> zoomChange, boolean isCaliforniaPriceEnabled, @NotNull final Function0<Unit> onMapInitialisedDone) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(markerTouchAction, "markerTouchAction");
        Intrinsics.checkNotNullParameter(zoomChange, "zoomChange");
        Intrinsics.checkNotNullParameter(onMapInitialisedDone, "onMapInitialisedDone");
        if (this.listHashCode != (mapData != null ? mapData.hashCode() : 0)) {
            if (mapData != null) {
                if (getEgMapView().isLaidOut()) {
                    initializeMapWithMarkers(mapData.m230116e());
                } else {
                    getEgMapView().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.expedia.cars.components.CarMapView$initializeMapData$1$1
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public void onGlobalLayout() {
                            this.this$0.getEgMapView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                            this.this$0.initializeMapWithMarkers(mapData.m230116e());
                        }
                    });
                }
            }
            getEgMapView().post(new Runnable() { // from class: com.expedia.cars.components.z0
                @Override // java.lang.Runnable
                public final void run() {
                    CarMapView.initializeMapData$lambda$11(this.f50896d, onMapInitialisedDone);
                }
            });
            this.listHashCode = mapData != null ? mapData.hashCode() : 0;
            this.action = action;
            this.markerTouchAction = markerTouchAction;
            this.zoomChange = zoomChange;
            this.isCaliforniaPriceEnabled = isCaliforniaPriceEnabled;
            this.onMapInitialisedDone = onMapInitialisedDone;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ce A[PHI: r3
  0x00ce: PHI (r3v18 tl.t4) = (r3v17 tl.t4), (r3v25 tl.t4) binds: [B:66:0x0101, B:47:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initializeMapWithMarkers(@org.jetbrains.annotations.NotNull java.util.List<tl.CarMap.Marker> r13) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.CarMapView.initializeMapWithMarkers(java.util.List):void");
    }

    @NotNull
    public final MapFeature.Type mapFeatureType(@NotNull EnumC48914kw carMapMarkerType) {
        Intrinsics.checkNotNullParameter(carMapMarkerType, "carMapMarkerType");
        return carMapMarkerType == EnumC48914kw.f194645g ? MapFeature.Type.PLACE : MapFeature.Type.PROPERTY;
    }

    @NotNull
    public final Set<String> mapQualifierType(@NotNull EnumC48914kw carMapMarkerType) {
        Intrinsics.checkNotNullParameter(carMapMarkerType, "carMapMarkerType");
        return carMapMarkerType == EnumC48914kw.f194645g ? C41080w.m123628d(MapFilterPill.CAR_MARKER) : C41080w.m123628d("Place Map Marker");
    }

    public final void onMapFeatureClick(@NotNull final MapFeature mapFeature) {
        Intrinsics.checkNotNullParameter(mapFeature, "mapFeature");
        this.selectedMapFeature = this.vendorDetailMap.get(mapFeature.getId());
        post(new Runnable() { // from class: com.expedia.cars.components.y0
            @Override // java.lang.Runnable
            public final void run() {
                CarMapView.onMapFeatureClick$lambda$28(this.f50861d, mapFeature);
            }
        });
    }

    public final void onMapLocationClick() {
        post(new Runnable() { // from class: com.expedia.cars.components.a1
            @Override // java.lang.Runnable
            public final void run() {
                CarMapView.onMapLocationClick$lambda$29(this.f49868d);
            }
        });
    }

    public final void resetMapPin() {
        EGMap eGMap = this.egMap;
        if (eGMap != null) {
            eGMap.clearSelectedMapFeature();
        }
        hideFooterIfVisible();
    }

    public final void setAction(@NotNull Function1<? super CarSearchResultsEvent, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.action = function1;
    }

    public final void setAnalytics(CarAnalytics carAnalytics) {
        this.analytics = carAnalytics;
    }

    public final void setAnalyticsAction(@NotNull Function1<? super CarAnalytics, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.analyticsAction = function1;
    }

    public final void setCameraMoveStartedListener(@NotNull Function1<? super CameraMoveReason, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.cameraMoveStartedListener = function1;
    }

    public final void setEgMap(EGMap eGMap) {
        this.egMap = eGMap;
    }

    public final void setGetDirectionAction(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.getDirectionAction = function1;
    }

    public final void setMapFeatures(@NotNull List<MapFeature> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mapFeatures = list;
    }

    public final void setMarkerTouchAction(@NotNull Function2<? super CarAction, ? super CardState, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.markerTouchAction = function2;
    }

    public final void setMinZoomLevel(float zoomLevel) {
        EGMap eGMap;
        if (zoomLevel <= 0.0f || (eGMap = this.egMap) == null) {
            return;
        }
        EGMap.DefaultImpls.changeCameraBounds$default(eGMap, Float.valueOf(zoomLevel), null, 2, null);
    }

    public final void setOnMapInitialisedDone(@NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onMapInitialisedDone = function0;
    }

    public final void setSelectedMapFeature(CarMapItemCard c73145u1) {
        this.selectedMapFeature = c73145u1;
    }

    public final void setSelectedMapLocationCard(CarDetailsMapLocationCard carDetailsMapLocationCard) {
        this.selectedMapLocationCard = carDetailsMapLocationCard;
    }

    public final void setZoomChange(@NotNull Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.zoomChange = function1;
    }

    public final void setupEGMap() {
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.5f);
        EGMap eGMap = getEgMapView().getEGMap();
        this.egMap = eGMap;
        if (eGMap != null) {
            EGMapConfiguration configuration = eGMap.getConfiguration();
            StyleExtensionKt.setIndoorEnabled(eGMap, false);
            GesturesExtensionKt.setTiltEnabled(eGMap, false);
            StyleExtensionKt.setUserLocationEnabled(eGMap, true);
            StyleExtensionKt.setCompassEnabled(eGMap, false);
            StyleExtensionKt.setUserLocationButtonEnabled(eGMap, false);
            Set setM123628d = C41080w.m123628d(ActionOnMapClick.CLOSE_POPUP);
            EGMapStyleConfiguration styleConfiguration = configuration.getStyleConfiguration();
            PermissionsUtils permissionsUtils = PermissionsUtils.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            EGMapStyleConfiguration eGMapStyleConfigurationCopy$default = EGMapStyleConfiguration.copy$default(styleConfiguration, false, false, permissionsUtils.havePermissionToAccessLocation(context), false, false, null, null, null, null, null, 1018, null);
            EGMapGesturesConfiguration eGMapGesturesConfigurationCopy$default = EGMapGesturesConfiguration.copy$default(configuration.getGesturesConfiguration(), false, false, false, false, 11, null);
            EGMapFeatureConfiguration placeFeatureConfiguration = configuration.getPlaceFeatureConfiguration();
            Map mapM123594n = C41077t.m123594n(TuplesKt.m122991a(C41080w.m123628d(MapFilterPill.CAR_MARKER), new Pair(fValueOf2, fValueOf)), TuplesKt.m122991a(C41080w.m123628d("Place Map Marker"), new Pair(fValueOf2, fValueOf)));
            Map mapM123594n2 = C41077t.m123594n(TuplesKt.m122991a(C41080w.m123628d(MapFilterPill.CAR_MARKER), 3), TuplesKt.m122991a(C41080w.m123628d("Place Map Marker"), 3));
            Set setM123628d2 = C41080w.m123628d(MapFilterPill.CAR_MARKER);
            MapIdentifiable.ActionOnClick actionOnClick = MapIdentifiable.ActionOnClick.SELECT;
            MapIdentifiable.ActionOnClick actionOnClick2 = MapIdentifiable.ActionOnClick.CENTER_CAMERA;
            Map mapM123594n3 = C41077t.m123594n(TuplesKt.m122991a(setM123628d2, C41063f.m123530q(actionOnClick, actionOnClick2)), TuplesKt.m122991a(C41080w.m123628d("Place Map Marker"), C41063f.m123530q(actionOnClick, actionOnClick2)));
            Set setM123628d3 = C41080w.m123628d(MapFilterPill.CAR_MARKER);
            MapIdentifiable.ActionOnSelect actionOnSelect = MapIdentifiable.ActionOnSelect.HIGHLIGHT;
            Map mapM123594n4 = C41077t.m123594n(TuplesKt.m122991a(setM123628d3, C41062e.m123518e(actionOnSelect)), TuplesKt.m122991a(C41080w.m123628d("Place Map Marker"), C41062e.m123518e(actionOnSelect)));
            Set setM123628d4 = C41080w.m123628d(MapFilterPill.CAR_MARKER);
            MapIdentifiable.ActionOnDeselect actionOnDeselect = MapIdentifiable.ActionOnDeselect.DEHIGHLIGHT;
            Map mapM123594n5 = C41077t.m123594n(TuplesKt.m122991a(setM123628d4, C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d("Place Map Marker"), C41062e.m123518e(actionOnDeselect)));
            Set setM123628d5 = C41080w.m123628d(MapFilterPill.CAR_MARKER);
            MapFeature.MarkerType markerType = MapFeature.MarkerType.PRICE;
            EGMap.DefaultImpls.setConfiguration$default(eGMap, configuration.copy(((-269189137) & 1) != 0 ? configuration.defaultZoomLevel : 0.0f, ((-269189137) & 2) != 0 ? configuration._mapProvider : null, ((-269189137) & 4) != 0 ? configuration.defaultPushDataAction : null, ((-269189137) & 8) != 0 ? configuration.centerCamera : false, ((-269189137) & 16) != 0 ? configuration.animateCameraMoves : true, ((-269189137) & 32) != 0 ? configuration.cameraAnimationDuration : 0, ((-269189137) & 64) != 0 ? configuration.cameraPadding : 0, ((-269189137) & 128) != 0 ? configuration._mapPaddingLeft : 0, ((-269189137) & 256) != 0 ? configuration._mapPaddingTop : 0, ((-269189137) & 512) != 0 ? configuration._mapPaddingRight : 0, ((-269189137) & 1024) != 0 ? configuration._mapPaddingBottom : 0, ((-269189137) & 2048) != 0 ? configuration._minZoomLevel : 0.0f, ((-269189137) & 4096) != 0 ? configuration._maxZoomLevel : 0.0f, ((-269189137) & Segment.SIZE) != 0 ? configuration.navigationWalkingLimit : 0, ((-269189137) & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? configuration._externalConfigEndpoint : null, ((-269189137) & 32768) != 0 ? configuration.markerFactory : getCarMarkerFactory(), ((-269189137) & 65536) != 0 ? configuration.actionOnMapClick : setM123628d, ((-269189137) & 131072) != 0 ? configuration.popupFactory : getCarPopupFactory(), ((-269189137) & 262144) != 0 ? configuration.pointOfInterestClickedListener : null, ((-269189137) & 524288) != 0 ? configuration.mapFeatureClickedListener : new CarMapView$setupEGMap$1$1(this), ((-269189137) & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? configuration.polygonClickedListener : null, ((-269189137) & 2097152) != 0 ? configuration.mapClickListener : null, ((-269189137) & 4194304) != 0 ? configuration.routeClickedListener : null, ((-269189137) & 8388608) != 0 ? configuration.clusterClickedListener : null, ((-269189137) & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? configuration.popupClickedListener : null, ((-269189137) & 33554432) != 0 ? configuration.cameraMoveStartedListener : null, ((-269189137) & 67108864) != 0 ? configuration.cameraMoveListener : null, ((-269189137) & 134217728) != 0 ? configuration.cameraMoveEndedListener : null, ((-269189137) & 268435456) != 0 ? configuration.zoomChangeListener : new EGMapZoomChangeListener() { // from class: com.expedia.cars.components.r0
                @Override // com.expedia.android.maps.api.EGMapZoomChangeListener
                public final void onZoomChanged(float f14) {
                    CarMapView.setupEGMap$lambda$21$lambda$20(this.f50560a, f14);
                }
            }, ((-269189137) & 536870912) != 0 ? configuration.tiltChangeListener : null, ((-269189137) & 1073741824) != 0 ? configuration.bearingChangeListener : null, ((-269189137) & Integer.MIN_VALUE) != 0 ? configuration.centerChangeListener : null, (407 & 1) != 0 ? configuration.mapLifecycleEventListener : null, (407 & 2) != 0 ? configuration.externalActionProvider : null, (407 & 4) != 0 ? configuration.mapLogger : null, (407 & 8) != 0 ? configuration._placeFeatureConfiguration : EGMapFeatureConfiguration.copy$default(placeFeatureConfiguration, C41077t.m123594n(TuplesKt.m122991a(setM123628d5, markerType), TuplesKt.m122991a(C41080w.m123628d("Place Map Marker"), markerType)), mapM123594n3, mapM123594n4, mapM123594n5, null, null, mapM123594n, null, null, null, null, null, null, mapM123594n2, null, null, null, 122800, null), (407 & 16) != 0 ? configuration._propertyFeatureConfiguration : null, (407 & 32) != 0 ? configuration._gesturesConfiguration : eGMapGesturesConfigurationCopy$default, (407 & 64) != 0 ? configuration._styleConfiguration : eGMapStyleConfigurationCopy$default, (407 & 128) != 0 ? configuration._routesConfiguration : null, (407 & 256) != 0 ? configuration._tileServerConfiguration : null), null, 2, null);
        }
    }

    public final void setupEGMapForDetailsPage() {
        EGMap eGMap = getEgMapView().getEGMap();
        this.egMap = eGMap;
        if (eGMap != null) {
            EGMapConfiguration configuration = eGMap.getConfiguration();
            EGMap.DefaultImpls.setConfiguration$default(eGMap, configuration.copy(((-269189137) & 1) != 0 ? configuration.defaultZoomLevel : 0.0f, ((-269189137) & 2) != 0 ? configuration._mapProvider : null, ((-269189137) & 4) != 0 ? configuration.defaultPushDataAction : null, ((-269189137) & 8) != 0 ? configuration.centerCamera : false, ((-269189137) & 16) != 0 ? configuration.animateCameraMoves : false, ((-269189137) & 32) != 0 ? configuration.cameraAnimationDuration : 0, ((-269189137) & 64) != 0 ? configuration.cameraPadding : 0, ((-269189137) & 128) != 0 ? configuration._mapPaddingLeft : 0, ((-269189137) & 256) != 0 ? configuration._mapPaddingTop : 0, ((-269189137) & 512) != 0 ? configuration._mapPaddingRight : 0, ((-269189137) & 1024) != 0 ? configuration._mapPaddingBottom : 0, ((-269189137) & 2048) != 0 ? configuration._minZoomLevel : 0.0f, ((-269189137) & 4096) != 0 ? configuration._maxZoomLevel : 0.0f, ((-269189137) & Segment.SIZE) != 0 ? configuration.navigationWalkingLimit : 0, ((-269189137) & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? configuration._externalConfigEndpoint : null, ((-269189137) & 32768) != 0 ? configuration.markerFactory : getCarDetailsMarkerFactory(), ((-269189137) & 65536) != 0 ? configuration.actionOnMapClick : null, ((-269189137) & 131072) != 0 ? configuration.popupFactory : null, ((-269189137) & 262144) != 0 ? configuration.pointOfInterestClickedListener : null, ((-269189137) & 524288) != 0 ? configuration.mapFeatureClickedListener : new EGMapFeatureClickedListener() { // from class: com.expedia.cars.components.s0
                @Override // com.expedia.android.maps.api.EGMapFeatureClickedListener
                public final void onMapFeatureClick(MapFeature mapFeature) {
                    CarMapView.setupEGMapForDetailsPage$lambda$25$lambda$22(this.f50591d, mapFeature);
                }
            }, ((-269189137) & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? configuration.polygonClickedListener : null, ((-269189137) & 2097152) != 0 ? configuration.mapClickListener : new EGMapClickedListener() { // from class: com.expedia.cars.components.t0
                @Override // com.expedia.android.maps.api.EGMapClickedListener
                public final void onMapClick(EGLatLng eGLatLng) {
                    CarMapView.setupEGMapForDetailsPage$lambda$25$lambda$23(this.f50632a, eGLatLng);
                }
            }, ((-269189137) & 4194304) != 0 ? configuration.routeClickedListener : null, ((-269189137) & 8388608) != 0 ? configuration.clusterClickedListener : null, ((-269189137) & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? configuration.popupClickedListener : null, ((-269189137) & 33554432) != 0 ? configuration.cameraMoveStartedListener : new EGMapCameraMoveStartedListener() { // from class: com.expedia.cars.components.u0
                @Override // com.expedia.android.maps.api.EGMapCameraMoveStartedListener
                public final void onCameraMoveStarted(CameraMoveReason cameraMoveReason) {
                    CarMapView.setupEGMapForDetailsPage$lambda$25$lambda$24(this.f50661a, cameraMoveReason);
                }
            }, ((-269189137) & 67108864) != 0 ? configuration.cameraMoveListener : null, ((-269189137) & 134217728) != 0 ? configuration.cameraMoveEndedListener : null, ((-269189137) & 268435456) != 0 ? configuration.zoomChangeListener : null, ((-269189137) & 536870912) != 0 ? configuration.tiltChangeListener : null, ((-269189137) & 1073741824) != 0 ? configuration.bearingChangeListener : null, ((-269189137) & Integer.MIN_VALUE) != 0 ? configuration.centerChangeListener : null, (407 & 1) != 0 ? configuration.mapLifecycleEventListener : null, (407 & 2) != 0 ? configuration.externalActionProvider : null, (407 & 4) != 0 ? configuration.mapLogger : null, (407 & 8) != 0 ? configuration._placeFeatureConfiguration : null, (407 & 16) != 0 ? configuration._propertyFeatureConfiguration : null, (407 & 32) != 0 ? configuration._gesturesConfiguration : null, (407 & 64) != 0 ? configuration._styleConfiguration : null, (407 & 128) != 0 ? configuration._routesConfiguration : null, (407 & 256) != 0 ? configuration._tileServerConfiguration : null), null, 2, null);
        }
    }

    public final void updateFooterCard(CarMapItemCard selectedMapFeature) {
        getFooterView().invalidate();
        getFooterView().setVisibility(0);
        getFooterView().setContent(C76975c.m241306c(-1311600575, true, new C132081(selectedMapFeature, this)));
        getFooterView().postDelayed(new Runnable() { // from class: com.expedia.cars.components.v0
            @Override // java.lang.Runnable
            public final void run() {
                CarMapView.updateFooterCard$lambda$18(this.f50757d);
            }
        }, 200L);
    }

    public final void updateProgress(boolean state) {
        if (state) {
            getMapLoader().setVisibility(0);
        } else {
            getMapLoader().setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarMapView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.carMarkerFactory = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.cars.components.q0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f50526d.getRequiredCarMarkerFactory();
            }
        });
        this.carDetailsMarkerFactory = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.cars.components.b1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f49886d.getRequiredCarDetailsMarkerFactory();
            }
        });
        this.carPopupFactory = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.cars.components.c1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CarMapView.carPopupFactory_delegate$lambda$2();
            }
        });
        this.egMapView = KotterKnifeKt.bindView(this, C13193R.id.car_eg_map_view);
        this.footerView = KotterKnifeKt.bindView(this, C13193R.id.car_eg_map_footer);
        this.mapLoader = KotterKnifeKt.bindView(this, C13193R.id.marker_loader);
        this.mapPadding = DeviceUtils.dpToPx(context, 50);
        this.listHashCode = Integer.MIN_VALUE;
        this.defaultZoomLevel = Float.MIN_VALUE;
        this.cardState = CardState.CLOSED;
        this.mapFeatures = new ArrayList();
        this.vendorDetailMap = new HashMap<>();
        this.vendorMarkerMap = new HashMap<>();
        this.action = new Function1() { // from class: com.expedia.cars.components.d1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarMapView.action$lambda$3((CarSearchResultsEvent) obj);
            }
        };
        this.markerTouchAction = new Function2() { // from class: com.expedia.cars.components.e1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CarMapView.markerTouchAction$lambda$4((CarAction) obj, (CarMapView.CardState) obj2);
            }
        };
        this.zoomChange = new Function1() { // from class: com.expedia.cars.components.f1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarMapView.zoomChange$lambda$5(((Boolean) obj).booleanValue());
            }
        };
        this.onMapInitialisedDone = new Function0() { // from class: com.expedia.cars.components.g1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.f159932a;
            }
        };
        this.getDirectionAction = new Function1() { // from class: com.expedia.cars.components.h1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarMapView.getDirectionAction$lambda$7((String) obj);
            }
        };
        this.analyticsAction = new Function1() { // from class: com.expedia.cars.components.i1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarMapView.analyticsAction$lambda$8((CarAnalytics) obj);
            }
        };
        this.cameraMoveStartedListener = new Function1() { // from class: com.expedia.cars.components.j1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarMapView.cameraMoveStartedListener$lambda$9((CameraMoveReason) obj);
            }
        };
        View.inflate(context, C13193R.layout.car_map, this);
        setupEGMap();
    }

    public final void updateFooterCard() {
        getFooterView().invalidate();
        getFooterView().setVisibility(0);
        getFooterView().setContent(C76975c.m241306c(-2119093172, true, new C132093()));
        getFooterView().postDelayed(new Runnable() { // from class: com.expedia.cars.components.x0
            @Override // java.lang.Runnable
            public final void run() {
                CarMapView.updateFooterCard$lambda$19(this.f50837d);
            }
        }, 200L);
    }

    public static /* synthetic */ void getAction$annotations() {
    }

    public static /* synthetic */ void getAnalytics$annotations() {
    }

    public static /* synthetic */ void getAnalyticsAction$annotations() {
    }

    public static /* synthetic */ void getCameraMoveStartedListener$annotations() {
    }

    public static /* synthetic */ void getFooterView$annotations() {
    }

    public static /* synthetic */ void getGetDirectionAction$annotations() {
    }

    public static /* synthetic */ void getMapLoader$annotations() {
    }

    public static /* synthetic */ void getMarkerTouchAction$annotations() {
    }

    public static /* synthetic */ void getOnMapInitialisedDone$annotations() {
    }

    public static /* synthetic */ void getSelectedMapFeature$annotations() {
    }

    public static /* synthetic */ void getSelectedMapLocationCard$annotations() {
    }

    public static /* synthetic */ void getVendorDetailMap$annotations() {
    }

    public static /* synthetic */ void getVendorMarkerMap$annotations() {
    }

    public static /* synthetic */ void getZoomChange$annotations() {
    }
}

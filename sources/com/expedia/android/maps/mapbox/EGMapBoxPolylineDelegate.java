package com.expedia.android.maps.mapbox;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.C9764R;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.Route;
import com.expedia.android.maps.common.ActionHandler;
import com.expedia.android.maps.presenter.EGMapAction;
import com.expedia.android.maps.presenter.RouteEvent;
import com.expedia.android.maps.routes.EGPolyline;
import com.expedia.bookings.utils.Constants;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.Style;
import com.mapbox.maps.plugin.annotation.AnnotationConfig;
import com.mapbox.maps.plugin.annotation.AnnotationPlugin;
import com.mapbox.maps.plugin.annotation.AnnotationPluginImplKt;
import com.mapbox.maps.plugin.annotation.OnAnnotationClickListener;
import com.mapbox.maps.plugin.annotation.generated.OnPolylineAnnotationClickListener;
import com.mapbox.maps.plugin.annotation.generated.PolylineAnnotation;
import com.mapbox.maps.plugin.annotation.generated.PolylineAnnotationManager;
import com.mapbox.maps.plugin.annotation.generated.PolylineAnnotationManagerKt;
import com.mapbox.maps.plugin.annotation.generated.PolylineAnnotationOptions;
import com.mapbox.maps.plugin.delegates.MapPluginProviderDelegate;
import com.mapbox.turf.TurfMeasurement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import p273h.C31123a;

/* compiled from: EGMapBoxPolylineDelegate.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010 \u001a\u00020!J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0015H\u0016J\u000e\u0010%\u001a\u00020!2\u0006\u0010&\u001a\u00020'J\u0010\u0010(\u001a\u00020!2\u0006\u0010)\u001a\u00020\u0014H\u0002J\u0010\u0010*\u001a\u00020!2\u0006\u0010+\u001a\u00020\u0014H\u0002J\u0010\u0010,\u001a\u00020!2\u0006\u0010+\u001a\u00020\u0014H\u0002J\b\u0010-\u001a\u00020!H\u0002J\u0018\u0010.\u001a\u00020\u00122\u0006\u0010/\u001a\u0002002\u0006\u0010)\u001a\u00020\u0014H\u0002J\u0018\u00101\u001a\u0002022\u0006\u0010/\u001a\u0002002\u0006\u00103\u001a\u000204H\u0002J(\u00105\u001a\u0002022\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000204H\u0002J \u0010;\u001a\u0002022\u0006\u00106\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010<\u001a\u000204H\u0002J\u001e\u0010=\u001a\b\u0012\u0004\u0012\u00020?0>2\u0006\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020?H\u0002R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001f\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fRB\u0010\u0010\u001a6\u0012\u0004\u0012\u00020\u0012\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00130\u0011j\u001a\u0012\u0004\u0012\u00020\u0012\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013`\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00140\u0011j\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0014`\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006B"}, m122960d2 = {"Lcom/expedia/android/maps/mapbox/EGMapBoxPolylineDelegate;", "Lcom/mapbox/maps/plugin/annotation/generated/OnPolylineAnnotationClickListener;", "mapView", "Lcom/mapbox/maps/MapView;", "getActionHandler", "Lkotlin/Function0;", "Lcom/expedia/android/maps/common/ActionHandler;", "Lcom/expedia/android/maps/presenter/EGMapAction;", "<init>", "(Lcom/mapbox/maps/MapView;Lkotlin/jvm/functions/Function0;)V", "getMapView", "()Lcom/mapbox/maps/MapView;", "setMapView", "(Lcom/mapbox/maps/MapView;)V", "getGetActionHandler", "()Lkotlin/jvm/functions/Function0;", "egPolylineToPolylineAnnotation", "Ljava/util/HashMap;", "", "Lkotlin/Pair;", "Lcom/expedia/android/maps/routes/EGPolyline;", "Lcom/mapbox/maps/plugin/annotation/generated/PolylineAnnotation;", "Lkotlin/collections/HashMap;", "polylineAnnotationToEGPolyline", "linePatternKeys", "", "polylineAnnotationManager", "Lcom/mapbox/maps/plugin/annotation/generated/PolylineAnnotationManager;", "mapStyle", "Lcom/mapbox/maps/Style;", "getMapStyle", "()Lcom/mapbox/maps/Style;", "onDestroy", "", "onAnnotationClick", "", "annotation", "handleRouteEvent", "event", "Lcom/expedia/android/maps/presenter/RouteEvent;", "addPolyline", "line", "removePolyline", "polyline", "updatePolyline", "clearPolylines", "verifyAndGetLinePatternKey", "context", "Landroid/content/Context;", "generateSolidBitmap", "Landroid/graphics/Bitmap;", "color", "", "generateDashBitmap", OTUXParamsKeys.OT_UX_WIDTH, "", "dashLength", "gapLength", "dashColor", "generateDotBitmap", "dotColor", "generateGeodesicPath", "", "Lcom/mapbox/geojson/Point;", "start", "end", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class EGMapBoxPolylineDelegate implements OnPolylineAnnotationClickListener {
    public static final int $stable = 8;

    @NotNull
    private final HashMap<String, Pair<EGPolyline, PolylineAnnotation>> egPolylineToPolylineAnnotation;

    @NotNull
    private final Function0<ActionHandler<EGMapAction>> getActionHandler;

    @NotNull
    private final List<String> linePatternKeys;
    private MapView mapView;
    private PolylineAnnotationManager polylineAnnotationManager;

    @NotNull
    private final HashMap<PolylineAnnotation, EGPolyline> polylineAnnotationToEGPolyline;

    /* compiled from: EGMapBoxPolylineDelegate.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Route.LineType.values().length];
            try {
                iArr[Route.LineType.STRAIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Route.LineType.GEODESIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Route.LineStyle.values().length];
            try {
                iArr2[Route.LineStyle.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[Route.LineStyle.DASH.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[Route.LineStyle.DOT.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EGMapBoxPolylineDelegate(MapView mapView, @NotNull Function0<? extends ActionHandler<EGMapAction>> getActionHandler) {
        AnnotationPlugin annotations;
        PolylineAnnotationManager polylineAnnotationManagerCreatePolylineAnnotationManager$default;
        Intrinsics.checkNotNullParameter(getActionHandler, "getActionHandler");
        this.mapView = mapView;
        this.getActionHandler = getActionHandler;
        this.egPolylineToPolylineAnnotation = new HashMap<>();
        this.polylineAnnotationToEGPolyline = new HashMap<>();
        this.linePatternKeys = new ArrayList();
        MapPluginProviderDelegate mapPluginProviderDelegate = this.mapView;
        PolylineAnnotationManager polylineAnnotationManager = null;
        if (mapPluginProviderDelegate != null && (annotations = AnnotationPluginImplKt.getAnnotations(mapPluginProviderDelegate)) != null && (polylineAnnotationManagerCreatePolylineAnnotationManager$default = PolylineAnnotationManagerKt.createPolylineAnnotationManager$default(annotations, (AnnotationConfig) null, 1, (Object) null)) != null) {
            polylineAnnotationManagerCreatePolylineAnnotationManager$default.addClickListener((OnAnnotationClickListener) this);
            polylineAnnotationManager = polylineAnnotationManagerCreatePolylineAnnotationManager$default;
        }
        this.polylineAnnotationManager = polylineAnnotationManager;
    }

    private final void addPolyline(EGPolyline line) {
        List listM123533t;
        MapView mapView;
        int i14 = WhenMappings.$EnumSwitchMapping$0[line.getLineType().ordinal()];
        if (i14 == 1) {
            List<EGLatLng> points = line.getPoints();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(points, 10));
            Iterator<T> it = points.iterator();
            while (it.hasNext()) {
                arrayList.add(EGMapBoxExtensionsKt.toPoint((EGLatLng) it.next(), true));
            }
            listM123533t = arrayList;
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            int i15 = 0;
            listM123533t = C41063f.m123533t(EGMapBoxExtensionsKt.toPoint$default((EGLatLng) CollectionsKt.m123361v0(line.getPoints()), false, 1, null));
            int size = line.getPoints().size() - 2;
            if (size >= 0) {
                while (true) {
                    int i16 = i15 + 1;
                    listM123533t.addAll(generateGeodesicPath(EGMapBoxExtensionsKt.toPoint(line.getPoints().get(i15), true), EGMapBoxExtensionsKt.toPoint(line.getPoints().get(i16), true)));
                    if (i15 == size) {
                        break;
                    } else {
                        i15 = i16;
                    }
                }
            }
        }
        PolylineAnnotationManager polylineAnnotationManager = this.polylineAnnotationManager;
        if (polylineAnnotationManager == null || (mapView = this.mapView) == null) {
            return;
        }
        PolylineAnnotationOptions polylineAnnotationOptionsWithPoints = new PolylineAnnotationOptions().withPoints(listM123533t);
        Context context = mapView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        PolylineAnnotation polylineAnnotationCreate = polylineAnnotationManager.create(polylineAnnotationOptionsWithPoints.withLinePattern(verifyAndGetLinePatternKey(context, line)).withLineWidth(line.getWidth() * 0.45f).withLineSortKey(line.getZIndex()));
        this.egPolylineToPolylineAnnotation.put(line.getId(), new Pair<>(line, polylineAnnotationCreate));
        this.polylineAnnotationToEGPolyline.put(polylineAnnotationCreate, line);
    }

    private final void clearPolylines() {
        PolylineAnnotationManager polylineAnnotationManager = this.polylineAnnotationManager;
        if (polylineAnnotationManager != null) {
            polylineAnnotationManager.deleteAll();
        }
        this.polylineAnnotationToEGPolyline.clear();
        this.egPolylineToPolylineAnnotation.clear();
    }

    private final Bitmap generateDashBitmap(float width, float dashLength, float gapLength, int dashColor) {
        float f14 = dashLength + gapLength;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) f14, (int) width, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setColor(dashColor);
        paint.setStyle(Paint.Style.FILL);
        canvas.drawRect(f14 * 0.25f, 0.0f, f14 * 0.75f, width, paint);
        return bitmapCreateBitmap;
    }

    private final Bitmap generateDotBitmap(float width, float gapLength, int dotColor) {
        float f14 = gapLength + width;
        int i14 = (int) f14;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i14, i14, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setColor(dotColor);
        paint.setStyle(Paint.Style.FILL);
        float f15 = 2;
        float f16 = f14 / f15;
        canvas.drawCircle(f16, f16, width / f15, paint);
        return bitmapCreateBitmap;
    }

    private final List<Point> generateGeodesicPath(Point start, Point end) {
        double dDistance = TurfMeasurement.distance(start, end, "meters");
        int iCeil = (int) Math.ceil(dDistance / Constants.LX_LAST_PAGE_INDEX);
        double d14 = dDistance / iCeil;
        double dBearing = TurfMeasurement.bearing(start, end);
        IntRange intRange = new IntRange(1, iCeil);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            Point point = start;
            arrayList.add(TurfMeasurement.destination(point, d14 * ((IntIterator) it).nextInt(), dBearing, "meters"));
            start = point;
        }
        return arrayList;
    }

    private final Bitmap generateSolidBitmap(Context context, int color) {
        Drawable drawableM92802b = C31123a.m92802b(context, C9764R.drawable.mapbox_line_solid);
        if (drawableM92802b != null) {
            drawableM92802b.setTint(color);
        }
        Intrinsics.m123812g(drawableM92802b);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawableM92802b.getIntrinsicWidth(), drawableM92802b.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawableM92802b.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawableM92802b.draw(canvas);
        return bitmapCreateBitmap;
    }

    private final Style getMapStyle() {
        MapboxMap mapboxMap;
        MapView mapView = this.mapView;
        if (mapView == null || (mapboxMap = mapView.getMapboxMap()) == null) {
            return null;
        }
        return mapboxMap.getStyle();
    }

    private final void removePolyline(EGPolyline polyline) {
        PolylineAnnotationManager polylineAnnotationManager;
        Pair<EGPolyline, PolylineAnnotation> pair = this.egPolylineToPolylineAnnotation.get(polyline.getId());
        if (pair != null && (polylineAnnotationManager = this.polylineAnnotationManager) != null) {
            polylineAnnotationManager.delete(pair.m122971f());
        }
        HashMap<PolylineAnnotation, EGPolyline> map = this.polylineAnnotationToEGPolyline;
        Pair<EGPolyline, PolylineAnnotation> pairRemove = this.egPolylineToPolylineAnnotation.remove(polyline.getId());
        TypeIntrinsics.m123875d(map).remove(pairRemove != null ? pairRemove.m122971f() : null);
    }

    private final void updatePolyline(EGPolyline polyline) {
        removePolyline(polyline);
        addPolyline(polyline);
    }

    private final String verifyAndGetLinePatternKey(Context context, EGPolyline line) {
        Bitmap bitmapGenerateSolidBitmap;
        String str = line.getLineStyle() + "_" + line.getColor() + "_" + line.getWidth() + "_" + line.getDashLength() + "_" + line.getGapLength();
        if (!this.linePatternKeys.contains(str)) {
            int i14 = WhenMappings.$EnumSwitchMapping$1[line.getLineStyle().ordinal()];
            if (i14 == 1) {
                bitmapGenerateSolidBitmap = generateSolidBitmap(context, line.getColor());
            } else if (i14 == 2) {
                bitmapGenerateSolidBitmap = generateDashBitmap(line.getWidth(), line.getDashLength() * 0.67499995f, line.getGapLength() * 0.67499995f, line.getColor());
            } else {
                if (i14 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                bitmapGenerateSolidBitmap = generateDotBitmap(line.getWidth(), line.getGapLength(), line.getColor());
            }
            Style mapStyle = getMapStyle();
            if (mapStyle != null) {
                mapStyle.addImage(str, bitmapGenerateSolidBitmap);
            }
            this.linePatternKeys.add(str);
        }
        return str;
    }

    @NotNull
    public final Function0<ActionHandler<EGMapAction>> getGetActionHandler() {
        return this.getActionHandler;
    }

    public final MapView getMapView() {
        return this.mapView;
    }

    public final void handleRouteEvent(@NotNull RouteEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.m123810e(event, RouteEvent.ClearPolylines.INSTANCE)) {
            clearPolylines();
            return;
        }
        if (event instanceof RouteEvent.AddPolyline) {
            addPolyline(((RouteEvent.AddPolyline) event).getPolyline());
        } else if (event instanceof RouteEvent.RemovePolyline) {
            removePolyline(((RouteEvent.RemovePolyline) event).getPolyline());
        } else {
            if (!(event instanceof RouteEvent.UpdatePolyline)) {
                throw new NoWhenBranchMatchedException();
            }
            updatePolyline(((RouteEvent.UpdatePolyline) event).getPolyline());
        }
    }

    public final void onDestroy() {
        clearPolylines();
        this.linePatternKeys.clear();
        PolylineAnnotationManager polylineAnnotationManager = this.polylineAnnotationManager;
        if (polylineAnnotationManager != null) {
            polylineAnnotationManager.removeClickListener((OnAnnotationClickListener) this);
            this.polylineAnnotationManager = null;
        }
        this.mapView = null;
    }

    public final void setMapView(MapView mapView) {
        this.mapView = mapView;
    }

    public boolean onAnnotationClick(@NotNull PolylineAnnotation annotation) {
        ActionHandler<EGMapAction> actionHandlerInvoke;
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        EGPolyline eGPolyline = this.polylineAnnotationToEGPolyline.get(annotation);
        if (eGPolyline == null || (actionHandlerInvoke = this.getActionHandler.invoke()) == null) {
            return true;
        }
        actionHandlerInvoke.handleAction(new EGMapAction.PolylineClicked(eGPolyline));
        return true;
    }
}

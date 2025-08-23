package com.expedia.android.maps.google;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.Route;
import com.expedia.android.maps.common.ActionHandler;
import com.expedia.android.maps.presenter.EGMapAction;
import com.expedia.android.maps.presenter.RouteEvent;
import com.expedia.android.maps.routes.EGPolyline;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.Dash;
import com.google.android.gms.maps.model.Dot;
import com.google.android.gms.maps.model.Gap;
import com.google.android.gms.maps.model.PatternItem;
import com.google.android.gms.maps.model.Polyline;
import com.google.android.gms.maps.model.PolylineOptions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGGoogleMapPolylineDelegate.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u000eH\u0002J\u0010\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u000eH\u0002J\u0010\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u000eH\u0002J\b\u0010\u001b\u001a\u00020\u0013H\u0002J\u0010\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u000fH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000RB\u0010\n\u001a6\u0012\u0004\u0012\u00020\f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r0\u000bj\u001a\u0012\u0004\u0012\u00020\f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000e0\u000bj\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000e`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/android/maps/google/EGGoogleMapPolylineDelegate;", "Lcom/google/android/gms/maps/GoogleMap$OnPolylineClickListener;", "map", "Lcom/google/android/gms/maps/GoogleMap;", "getActionHandler", "Lkotlin/Function0;", "Lcom/expedia/android/maps/common/ActionHandler;", "Lcom/expedia/android/maps/presenter/EGMapAction;", "<init>", "(Lcom/google/android/gms/maps/GoogleMap;Lkotlin/jvm/functions/Function0;)V", "egPolylineToPolyline", "Ljava/util/HashMap;", "", "Lkotlin/Pair;", "Lcom/expedia/android/maps/routes/EGPolyline;", "Lcom/google/android/gms/maps/model/Polyline;", "Lkotlin/collections/HashMap;", "polylineToEGPolyline", "onDestroy", "", "handleRouteEvent", "event", "Lcom/expedia/android/maps/presenter/RouteEvent;", "addPolyline", "line", "removePolyline", "updatePolyline", "clearPolylines", "onPolylineClick", "polylineClicked", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class EGGoogleMapPolylineDelegate implements GoogleMap.OnPolylineClickListener {
    public static final int $stable = 8;

    @NotNull
    private final HashMap<String, Pair<EGPolyline, Polyline>> egPolylineToPolyline;

    @NotNull
    private final Function0<ActionHandler<EGMapAction>> getActionHandler;
    private GoogleMap map;

    @NotNull
    private final HashMap<Polyline, EGPolyline> polylineToEGPolyline;

    /* compiled from: EGGoogleMapPolylineDelegate.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Route.LineStyle.values().length];
            try {
                iArr[Route.LineStyle.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Route.LineStyle.DASH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Route.LineStyle.DOT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EGGoogleMapPolylineDelegate(GoogleMap googleMap, @NotNull Function0<? extends ActionHandler<EGMapAction>> getActionHandler) {
        Intrinsics.checkNotNullParameter(getActionHandler, "getActionHandler");
        this.map = googleMap;
        this.getActionHandler = getActionHandler;
        this.egPolylineToPolyline = new HashMap<>();
        this.polylineToEGPolyline = new HashMap<>();
        GoogleMap googleMap2 = this.map;
        if (googleMap2 != null) {
            googleMap2.setOnPolylineClickListener(this);
        }
    }

    private final void addPolyline(EGPolyline line) {
        List<PatternItem> listM123530q;
        int i14 = WhenMappings.$EnumSwitchMapping$0[line.getLineStyle().ordinal()];
        if (i14 == 1) {
            listM123530q = null;
        } else if (i14 == 2) {
            listM123530q = C41063f.m123530q(new Dash(line.getDashLength() * 1.5f), new Gap(line.getGapLength() * 1.5f));
        } else {
            if (i14 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            listM123530q = C41063f.m123530q(new Dot(), new Gap(line.getGapLength()));
        }
        boolean z14 = line.getLineType() == Route.LineType.GEODESIC;
        GoogleMap googleMap = this.map;
        if (googleMap != null) {
            PolylineOptions polylineOptions = new PolylineOptions();
            List<EGLatLng> points = line.getPoints();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(points, 10));
            Iterator<T> it = points.iterator();
            while (it.hasNext()) {
                arrayList.add(EGGoogleMapExtensionsKt.toLatLng((EGLatLng) it.next()));
            }
            Polyline polylineAddPolyline = googleMap.addPolyline(polylineOptions.addAll(arrayList).width(line.getWidth()).color(line.getColor()).zIndex(line.getZIndex()).pattern(listM123530q).geodesic(z14).clickable(true));
            Intrinsics.checkNotNullExpressionValue(polylineAddPolyline, "addPolyline(...)");
            this.egPolylineToPolyline.put(line.getId(), new Pair<>(line, polylineAddPolyline));
            this.polylineToEGPolyline.put(polylineAddPolyline, line);
        }
    }

    private final void clearPolylines() {
        Set<Polyline> setKeySet = this.polylineToEGPolyline.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            ((Polyline) it.next()).remove();
        }
        this.polylineToEGPolyline.clear();
        this.egPolylineToPolyline.clear();
    }

    private final void removePolyline(EGPolyline line) {
        Polyline polylineM122971f;
        Pair<EGPolyline, Polyline> pairRemove = this.egPolylineToPolyline.remove(line.getId());
        if (pairRemove == null || (polylineM122971f = pairRemove.m122971f()) == null) {
            return;
        }
        polylineM122971f.remove();
    }

    private final void updatePolyline(EGPolyline line) {
        removePolyline(line);
        addPolyline(line);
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
        GoogleMap googleMap = this.map;
        if (googleMap != null) {
            googleMap.setOnPolylineClickListener(null);
        }
        this.map = null;
    }

    @Override // com.google.android.gms.maps.GoogleMap.OnPolylineClickListener
    public void onPolylineClick(@NotNull Polyline polylineClicked) {
        ActionHandler<EGMapAction> actionHandlerInvoke;
        Intrinsics.checkNotNullParameter(polylineClicked, "polylineClicked");
        EGPolyline eGPolyline = this.polylineToEGPolyline.get(polylineClicked);
        if (eGPolyline == null || (actionHandlerInvoke = this.getActionHandler.invoke()) == null) {
            return;
        }
        actionHandlerInvoke.handleAction(new EGMapAction.PolylineClicked(eGPolyline));
    }
}

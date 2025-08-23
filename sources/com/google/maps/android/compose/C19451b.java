package com.google.maps.android.compose;

import android.content.Context;
import android.view.View;
import androidx.compose.p019ui.platform.AbstractComposeView;
import androidx.compose.runtime.AbstractC3050c;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.maps.MapView;
import com.google.maps.android.compose.InterfaceC19450a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p385io.CloseableKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapComposeViewRender.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\t\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/google/android/gms/maps/MapView;", "Landroidx/compose/ui/platform/AbstractComposeView;", "view", "Lkotlin/Function1;", "Landroid/view/View;", "", "onAddedToWindow", "Landroidx/compose/runtime/c;", "parentContext", "b", "(Lcom/google/android/gms/maps/MapView;Landroidx/compose/ui/platform/AbstractComposeView;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/c;)V", "Lcom/google/maps/android/compose/a;", "d", "(Lcom/google/android/gms/maps/MapView;Landroidx/compose/ui/platform/AbstractComposeView;Landroidx/compose/runtime/c;)Lcom/google/maps/android/compose/a;", "Lcom/google/maps/android/compose/NoDrawContainerView;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/android/gms/maps/MapView;)Lcom/google/maps/android/compose/NoDrawContainerView;", "maps-compose_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.google.maps.android.compose.b */
/* loaded from: classes10.dex */
public final class C19451b {

    /* compiled from: MapComposeViewRender.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"com/google/maps/android/compose/b$a", "Lcom/google/maps/android/compose/a;", "", "dispose", "()V", "maps-compose_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.google.maps.android.compose.b$a */
    public static final class a implements InterfaceC19450a {

        /* renamed from: d */
        public final /* synthetic */ NoDrawContainerView f64315d;

        /* renamed from: e */
        public final /* synthetic */ AbstractComposeView f64316e;

        public a(NoDrawContainerView noDrawContainerView, AbstractComposeView abstractComposeView) {
            this.f64315d = noDrawContainerView;
            this.f64316e = abstractComposeView;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            InterfaceC19450a.a.m54001a(this);
        }

        @Override // com.google.maps.android.compose.InterfaceC19450a
        public void dispose() {
            this.f64315d.removeView(this.f64316e);
        }
    }

    /* renamed from: a */
    public static final NoDrawContainerView m54002a(MapView mapView) {
        NoDrawContainerView noDrawContainerView = (NoDrawContainerView) mapView.findViewById(C19449R.id.maps_compose_nodraw_container_view);
        if (noDrawContainerView != null) {
            return noDrawContainerView;
        }
        Context context = mapView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        NoDrawContainerView noDrawContainerView2 = new NoDrawContainerView(context);
        noDrawContainerView2.setId(C19449R.id.maps_compose_nodraw_container_view);
        mapView.addView(noDrawContainerView2);
        return noDrawContainerView2;
    }

    /* renamed from: b */
    public static final void m54003b(@NotNull MapView mapView, @NotNull AbstractComposeView view, Function1<? super View, Unit> function1, @NotNull AbstractC3050c parentContext) {
        Intrinsics.checkNotNullParameter(mapView, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parentContext, "parentContext");
        InterfaceC19450a interfaceC19450aM54005d = m54005d(mapView, view, parentContext);
        if (function1 != null) {
            try {
                function1.invoke(view);
                Unit unit = Unit.f159932a;
            } finally {
            }
        }
        CloseableKt.m123703a(interfaceC19450aM54005d, null);
    }

    /* renamed from: c */
    public static /* synthetic */ void m54004c(MapView mapView, AbstractComposeView abstractComposeView, Function1 function1, AbstractC3050c abstractC3050c, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            function1 = null;
        }
        m54003b(mapView, abstractComposeView, function1, abstractC3050c);
    }

    @NotNull
    /* renamed from: d */
    public static final InterfaceC19450a m54005d(@NotNull MapView mapView, @NotNull AbstractComposeView view, @NotNull AbstractC3050c parentContext) {
        Intrinsics.checkNotNullParameter(mapView, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parentContext, "parentContext");
        NoDrawContainerView noDrawContainerViewM54002a = m54002a(mapView);
        noDrawContainerViewM54002a.addView(view);
        view.setParentCompositionContext(parentContext);
        return new a(noDrawContainerViewM54002a, view);
    }
}

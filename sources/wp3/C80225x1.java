package wp3;

import android.view.View;
import androidx.compose.runtime.AbstractC3050c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.AdvancedMarkerOptions;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PinConfig;
import com.google.maps.android.compose.MapApplier;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.Arrays;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p658v0.C76975c;
import p723x0.C81225c;
import p723x0.InterfaceC81233k;

/* compiled from: Marker.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u001a%\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0096\u0002\u0010#\u001a\u00020\u001d2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u000e2\b\b\u0002\u0010\u0014\u001a\u00020\f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u00102\b\b\u0002\u0010\u0019\u001a\u00020\f2\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00100\u001a2\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001d0\u001a2\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001d0\u001a2\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001d0\u001a2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001d0!H\u0007ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001a°\u0002\u0010)\u001a\u00020\u001d2\b\b\u0002\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\b\b\u0002\u0010\u0013\u001a\u00020\u000e2\b\b\u0002\u0010\u0014\u001a\u00020\f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u00102\b\b\u0002\u0010\u0019\u001a\u00020\f2\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00100\u001a2\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001d0\u001a2\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001d0\u001a2\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001d0\u001a2\u0016\b\u0002\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001a2\u0016\b\u0002\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001aH\u0003ø\u0001\u0000¢\u0006\u0004\b)\u0010*\u001a\u0096\u0002\u00101\u001a\u00020\u001d2\b\b\u0002\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u000e2\b\b\u0002\u0010\u0014\u001a\u00020\f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u00102\b\b\u0002\u0010\u0019\u001a\u00020\f2\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00100\u001a2\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001d0\u001a2\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001d0\u001a2\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001d0\u001a2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\b\b\u0002\u00100\u001a\u00020/H\u0007ø\u0001\u0000¢\u0006\u0004\b1\u00102\u001aÆ\u0002\u00103\u001a\u00020\u001d2\b\b\u0002\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u000e2\b\b\u0002\u0010\u0014\u001a\u00020\f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u00102\b\b\u0002\u0010\u0019\u001a\u00020\f2\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00100\u001a2\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001d0\u001a2\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001d0\u001a2\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001d0\u001a2\u0016\b\u0002\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001a2\u0016\b\u0002\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001a2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\b\b\u0002\u00100\u001a\u00020/H\u0003ø\u0001\u0000¢\u0006\u0004\b3\u00104\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00065"}, m122960d2 = {"", Element.JSON_PROPERTY_KEY, "Lcom/google/android/gms/maps/model/LatLng;", "position", "Lwp3/z1;", "g", "(Ljava/lang/String;Lcom/google/android/gms/maps/model/LatLng;Landroidx/compose/runtime/a;II)Lwp3/z1;", "", "", C20312i.a.f69511n, "state", "contentDescription", "", "alpha", "Ld1/g;", "anchor", "", "draggable", "flat", "infoWindowAnchor", "rotation", "snippet", "tag", "title", "visible", "zIndex", "Lkotlin/Function1;", "Lcom/google/android/gms/maps/model/Marker;", "onClick", "", "onInfoWindowClick", "onInfoWindowClose", "onInfoWindowLongClick", "Lkotlin/Function0;", "content", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "([Ljava/lang/Object;Lwp3/z1;Ljava/lang/String;FJZZJFLjava/lang/String;Ljava/lang/Object;Ljava/lang/String;ZFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "Lcom/google/android/gms/maps/model/BitmapDescriptor;", IconElement.JSON_PROPERTY_ICON, "infoWindow", "infoContent", "d", "(Lwp3/z1;Ljava/lang/String;FJZZLcom/google/android/gms/maps/model/BitmapDescriptor;JFLjava/lang/String;Ljava/lang/Object;Ljava/lang/String;ZFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "Lcom/google/android/gms/maps/model/PinConfig;", "pinConfig", "Landroid/view/View;", "iconView", "", "collisionBehavior", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/z1;Ljava/lang/String;FJZZJFLjava/lang/String;Ljava/lang/Object;Ljava/lang/String;ZFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/google/android/gms/maps/model/PinConfig;Landroid/view/View;ILandroidx/compose/runtime/a;III)V", "b", "(Lwp3/z1;Ljava/lang/String;FJZZJFLjava/lang/String;Ljava/lang/Object;Ljava/lang/String;ZFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lcom/google/android/gms/maps/model/PinConfig;Landroid/view/View;ILandroidx/compose/runtime/a;IIII)V", "maps-compose_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wp3.x1 */
/* loaded from: classes10.dex */
public final class C80225x1 {

    /* compiled from: Marker.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.x1$a */
    public static final class a extends Lambda implements Function1<Marker, Boolean> {

        /* renamed from: d */
        public static final a f331481d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull Marker it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.FALSE;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/y1;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;F)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$a0 */
    public static final class a0 extends Lambda implements Function2<C80228y1, Float, Unit> {

        /* renamed from: d */
        public static final a0 f331482d = new a0();

        public a0() {
            super(2);
        }

        /* renamed from: a */
        public final void m253480a(@NotNull C80228y1 update, float f14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getMarker().setAlpha(f14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, Float f14) {
            m253480a(c80228y1, f14.floatValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Lwp3/y1;", "Lkotlin/Function1;", "Lcom/google/android/gms/maps/model/Marker;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;Lkotlin/jvm/functions/Function1;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$a1 */
    public static final class a1 extends Lambda implements Function2<C80228y1, Function1<? super Marker, ? extends Boolean>, Unit> {

        /* renamed from: d */
        public static final a1 f331483d = new a1();

        public a1() {
            super(2);
        }

        /* renamed from: a */
        public final void m253481a(@NotNull C80228y1 update, @NotNull Function1<? super Marker, Boolean> it) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            Intrinsics.checkNotNullParameter(it, "it");
            update.m253551r(it);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, Function1<? super Marker, ? extends Boolean> function1) {
            m253481a(c80228y1, function1);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.x1$b */
    public static final class b extends Lambda implements Function1<Marker, Unit> {

        /* renamed from: d */
        public static final b f331484d = new b();

        public b() {
            super(1);
        }

        /* renamed from: a */
        public final void m253482a(@NotNull Marker it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Marker marker) {
            m253482a(marker);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/y1;", "Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;J)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$b0 */
    public static final class b0 extends Lambda implements Function2<C80228y1, C21061g, Unit> {

        /* renamed from: d */
        public static final b0 f331485d = new b0();

        public b0() {
            super(2);
        }

        /* renamed from: a */
        public final void m253483a(@NotNull C80228y1 update, long j14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getMarker().setAnchor(C21061g.m61896m(j14), C21061g.m61897n(j14));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, C21061g c21061g) {
            m253483a(c80228y1, c21061g.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lwp3/y1;", "Lkotlin/Function1;", "Lcom/google/android/gms/maps/model/Marker;", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;Lkotlin/jvm/functions/Function1;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$b1 */
    public static final class b1 extends Lambda implements Function2<C80228y1, Function1<? super Marker, ? extends Unit>, Unit> {

        /* renamed from: d */
        public static final b1 f331486d = new b1();

        public b1() {
            super(2);
        }

        /* renamed from: a */
        public final void m253484a(@NotNull C80228y1 update, @NotNull Function1<? super Marker, Unit> it) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            Intrinsics.checkNotNullParameter(it, "it");
            update.m253548o(it);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, Function1<? super Marker, ? extends Unit> function1) {
            m253484a(c80228y1, function1);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.x1$c */
    public static final class c extends Lambda implements Function1<Marker, Unit> {

        /* renamed from: d */
        public static final c f331487d = new c();

        public c() {
            super(1);
        }

        /* renamed from: a */
        public final void m253485a(@NotNull Marker it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Marker marker) {
            m253485a(marker);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/y1;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;Z)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$c0 */
    public static final class c0 extends Lambda implements Function2<C80228y1, Boolean, Unit> {

        /* renamed from: d */
        public static final c0 f331488d = new c0();

        public c0() {
            super(2);
        }

        /* renamed from: a */
        public final void m253486a(@NotNull C80228y1 update, boolean z14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getMarker().setDraggable(z14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, Boolean bool) {
            m253486a(c80228y1, bool.booleanValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lwp3/y1;", "Lkotlin/Function1;", "Lcom/google/android/gms/maps/model/Marker;", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;Lkotlin/jvm/functions/Function1;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$c1 */
    public static final class c1 extends Lambda implements Function2<C80228y1, Function1<? super Marker, ? extends Unit>, Unit> {

        /* renamed from: d */
        public static final c1 f331489d = new c1();

        public c1() {
            super(2);
        }

        /* renamed from: a */
        public final void m253487a(@NotNull C80228y1 update, @NotNull Function1<? super Marker, Unit> it) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            Intrinsics.checkNotNullParameter(it, "it");
            update.m253549p(it);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, Function1<? super Marker, ? extends Unit> function1) {
            m253487a(c80228y1, function1);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.x1$d */
    public static final class d extends Lambda implements Function1<Marker, Unit> {

        /* renamed from: d */
        public static final d f331490d = new d();

        public d() {
            super(1);
        }

        /* renamed from: a */
        public final void m253488a(@NotNull Marker it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Marker marker) {
            m253488a(marker);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.x1$d0 */
    public static final class d0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: A */
        public final /* synthetic */ int f331491A;

        /* renamed from: B */
        public final /* synthetic */ int f331492B;

        /* renamed from: C */
        public final /* synthetic */ int f331493C;

        /* renamed from: d */
        public final /* synthetic */ C80231z1 f331494d;

        /* renamed from: e */
        public final /* synthetic */ String f331495e;

        /* renamed from: f */
        public final /* synthetic */ float f331496f;

        /* renamed from: g */
        public final /* synthetic */ long f331497g;

        /* renamed from: h */
        public final /* synthetic */ boolean f331498h;

        /* renamed from: i */
        public final /* synthetic */ boolean f331499i;

        /* renamed from: j */
        public final /* synthetic */ long f331500j;

        /* renamed from: k */
        public final /* synthetic */ float f331501k;

        /* renamed from: l */
        public final /* synthetic */ String f331502l;

        /* renamed from: m */
        public final /* synthetic */ Object f331503m;

        /* renamed from: n */
        public final /* synthetic */ String f331504n;

        /* renamed from: o */
        public final /* synthetic */ boolean f331505o;

        /* renamed from: p */
        public final /* synthetic */ float f331506p;

        /* renamed from: q */
        public final /* synthetic */ Function1<Marker, Boolean> f331507q;

        /* renamed from: r */
        public final /* synthetic */ Function1<Marker, Unit> f331508r;

        /* renamed from: s */
        public final /* synthetic */ Function1<Marker, Unit> f331509s;

        /* renamed from: t */
        public final /* synthetic */ Function1<Marker, Unit> f331510t;

        /* renamed from: u */
        public final /* synthetic */ Function3<Marker, InterfaceC3048a, Integer, Unit> f331511u;

        /* renamed from: v */
        public final /* synthetic */ Function3<Marker, InterfaceC3048a, Integer, Unit> f331512v;

        /* renamed from: w */
        public final /* synthetic */ PinConfig f331513w;

        /* renamed from: x */
        public final /* synthetic */ View f331514x;

        /* renamed from: y */
        public final /* synthetic */ int f331515y;

        /* renamed from: z */
        public final /* synthetic */ int f331516z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d0(C80231z1 c80231z1, String str, float f14, long j14, boolean z14, boolean z15, long j15, float f15, String str2, Object obj, String str3, boolean z16, float f16, Function1<? super Marker, Boolean> function1, Function1<? super Marker, Unit> function12, Function1<? super Marker, Unit> function13, Function1<? super Marker, Unit> function14, Function3<? super Marker, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super Marker, ? super InterfaceC3048a, ? super Integer, Unit> function32, PinConfig pinConfig, View view, int i14, int i15, int i16, int i17, int i18) {
            super(2);
            this.f331494d = c80231z1;
            this.f331495e = str;
            this.f331496f = f14;
            this.f331497g = j14;
            this.f331498h = z14;
            this.f331499i = z15;
            this.f331500j = j15;
            this.f331501k = f15;
            this.f331502l = str2;
            this.f331503m = obj;
            this.f331504n = str3;
            this.f331505o = z16;
            this.f331506p = f16;
            this.f331507q = function1;
            this.f331508r = function12;
            this.f331509s = function13;
            this.f331510t = function14;
            this.f331511u = function3;
            this.f331512v = function32;
            this.f331513w = pinConfig;
            this.f331514x = view;
            this.f331515y = i14;
            this.f331516z = i15;
            this.f331491A = i16;
            this.f331492B = i17;
            this.f331493C = i18;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C80225x1.m253473b(this.f331494d, this.f331495e, this.f331496f, this.f331497g, this.f331498h, this.f331499i, this.f331500j, this.f331501k, this.f331502l, this.f331503m, this.f331504n, this.f331505o, this.f331506p, this.f331507q, this.f331508r, this.f331509s, this.f331510t, this.f331511u, this.f331512v, this.f331513w, this.f331514x, this.f331515y, interfaceC3048a, C53512x1.m167679a(this.f331516z | 1), C53512x1.m167679a(this.f331491A), C53512x1.m167679a(this.f331492B), this.f331493C);
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lwp3/y1;", "Lkotlin/Function1;", "Lcom/google/android/gms/maps/model/Marker;", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;Lkotlin/jvm/functions/Function1;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$d1 */
    public static final class d1 extends Lambda implements Function2<C80228y1, Function1<? super Marker, ? extends Unit>, Unit> {

        /* renamed from: d */
        public static final d1 f331517d = new d1();

        public d1() {
            super(2);
        }

        /* renamed from: a */
        public final void m253489a(@NotNull C80228y1 update, @NotNull Function1<? super Marker, Unit> it) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            Intrinsics.checkNotNullParameter(it, "it");
            update.m253550q(it);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, Function1<? super Marker, ? extends Unit> function1) {
            m253489a(c80228y1, function1);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.x1$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C80231z1 f331518d;

        /* renamed from: e */
        public final /* synthetic */ String f331519e;

        /* renamed from: f */
        public final /* synthetic */ float f331520f;

        /* renamed from: g */
        public final /* synthetic */ long f331521g;

        /* renamed from: h */
        public final /* synthetic */ boolean f331522h;

        /* renamed from: i */
        public final /* synthetic */ boolean f331523i;

        /* renamed from: j */
        public final /* synthetic */ long f331524j;

        /* renamed from: k */
        public final /* synthetic */ float f331525k;

        /* renamed from: l */
        public final /* synthetic */ String f331526l;

        /* renamed from: m */
        public final /* synthetic */ Object f331527m;

        /* renamed from: n */
        public final /* synthetic */ String f331528n;

        /* renamed from: o */
        public final /* synthetic */ boolean f331529o;

        /* renamed from: p */
        public final /* synthetic */ float f331530p;

        /* renamed from: q */
        public final /* synthetic */ Function1<Marker, Boolean> f331531q;

        /* renamed from: r */
        public final /* synthetic */ Function1<Marker, Unit> f331532r;

        /* renamed from: s */
        public final /* synthetic */ Function1<Marker, Unit> f331533s;

        /* renamed from: t */
        public final /* synthetic */ Function1<Marker, Unit> f331534t;

        /* renamed from: u */
        public final /* synthetic */ PinConfig f331535u;

        /* renamed from: v */
        public final /* synthetic */ View f331536v;

        /* renamed from: w */
        public final /* synthetic */ int f331537w;

        /* renamed from: x */
        public final /* synthetic */ int f331538x;

        /* renamed from: y */
        public final /* synthetic */ int f331539y;

        /* renamed from: z */
        public final /* synthetic */ int f331540z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(C80231z1 c80231z1, String str, float f14, long j14, boolean z14, boolean z15, long j15, float f15, String str2, Object obj, String str3, boolean z16, float f16, Function1<? super Marker, Boolean> function1, Function1<? super Marker, Unit> function12, Function1<? super Marker, Unit> function13, Function1<? super Marker, Unit> function14, PinConfig pinConfig, View view, int i14, int i15, int i16, int i17) {
            super(2);
            this.f331518d = c80231z1;
            this.f331519e = str;
            this.f331520f = f14;
            this.f331521g = j14;
            this.f331522h = z14;
            this.f331523i = z15;
            this.f331524j = j15;
            this.f331525k = f15;
            this.f331526l = str2;
            this.f331527m = obj;
            this.f331528n = str3;
            this.f331529o = z16;
            this.f331530p = f16;
            this.f331531q = function1;
            this.f331532r = function12;
            this.f331533s = function13;
            this.f331534t = function14;
            this.f331535u = pinConfig;
            this.f331536v = view;
            this.f331537w = i14;
            this.f331538x = i15;
            this.f331539y = i16;
            this.f331540z = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C80225x1.m253472a(this.f331518d, this.f331519e, this.f331520f, this.f331521g, this.f331522h, this.f331523i, this.f331524j, this.f331525k, this.f331526l, this.f331527m, this.f331528n, this.f331529o, this.f331530p, this.f331531q, this.f331532r, this.f331533s, this.f331534t, this.f331535u, this.f331536v, this.f331537w, interfaceC3048a, C53512x1.m167679a(this.f331538x | 1), C53512x1.m167679a(this.f331539y), this.f331540z);
        }
    }

    /* compiled from: Composables.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0007\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u000e\b\u0001\u0010\u0003\u0018\u0001*\u0006\u0012\u0002\b\u00030\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"", "T", "Ln0/e;", "E", "invoke", "()Ljava/lang/Object;", "androidx/compose/runtime/ComposablesKt$ComposeNode$1", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: wp3.x1$e0 */
    public static final class e0 extends Lambda implements Function0<C80228y1> {

        /* renamed from: d */
        public final /* synthetic */ Function0 f331541d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e0(Function0 function0) {
            super(0);
            this.f331541d = function0;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, wp3.y1] */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final C80228y1 invoke() {
            return this.f331541d.invoke();
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lwp3/y1;", "Lkotlin/Function1;", "Lcom/google/android/gms/maps/model/Marker;", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;Lkotlin/jvm/functions/Function3;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$e1 */
    public static final class e1 extends Lambda implements Function2<C80228y1, Function3<? super Marker, ? super InterfaceC3048a, ? super Integer, ? extends Unit>, Unit> {

        /* renamed from: d */
        public static final e1 f331542d = new e1();

        public e1() {
            super(2);
        }

        /* renamed from: a */
        public final void m253490a(@NotNull C80228y1 update, Function3<? super Marker, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.m253546m(function3);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, Function3<? super Marker, ? super InterfaceC3048a, ? super Integer, ? extends Unit> function3) {
            m253490a(c80228y1, function3);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.x1$f */
    public static final class f extends Lambda implements Function1<Marker, Boolean> {

        /* renamed from: d */
        public static final f f331543d = new f();

        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull Marker it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.FALSE;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.x1$f0 */
    public static final class f0 extends Lambda implements Function1<Marker, Boolean> {

        /* renamed from: d */
        public static final f0 f331544d = new f0();

        public f0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull Marker it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.FALSE;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lwp3/y1;", "Lkotlin/Function1;", "Lcom/google/android/gms/maps/model/Marker;", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;Lkotlin/jvm/functions/Function3;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$f1 */
    public static final class f1 extends Lambda implements Function2<C80228y1, Function3<? super Marker, ? super InterfaceC3048a, ? super Integer, ? extends Unit>, Unit> {

        /* renamed from: d */
        public static final f1 f331545d = new f1();

        public f1() {
            super(2);
        }

        /* renamed from: a */
        public final void m253493a(@NotNull C80228y1 update, Function3<? super Marker, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.m253547n(function3);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, Function3<? super Marker, ? super InterfaceC3048a, ? super Integer, ? extends Unit> function3) {
            m253493a(c80228y1, function3);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.x1$g */
    public static final class g extends Lambda implements Function1<Marker, Unit> {

        /* renamed from: d */
        public static final g f331546d = new g();

        public g() {
            super(1);
        }

        /* renamed from: a */
        public final void m253494a(@NotNull Marker it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Marker marker) {
            m253494a(marker);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.x1$g0 */
    public static final class g0 extends Lambda implements Function1<Marker, Unit> {

        /* renamed from: d */
        public static final g0 f331547d = new g0();

        public g0() {
            super(1);
        }

        /* renamed from: a */
        public final void m253495a(@NotNull Marker it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Marker marker) {
            m253495a(marker);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/y1;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;F)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$g1 */
    public static final class g1 extends Lambda implements Function2<C80228y1, Float, Unit> {

        /* renamed from: d */
        public static final g1 f331548d = new g1();

        public g1() {
            super(2);
        }

        /* renamed from: a */
        public final void m253496a(@NotNull C80228y1 update, float f14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getMarker().setAlpha(f14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, Float f14) {
            m253496a(c80228y1, f14.floatValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.x1$h */
    public static final class h extends Lambda implements Function1<Marker, Unit> {

        /* renamed from: d */
        public static final h f331549d = new h();

        public h() {
            super(1);
        }

        /* renamed from: a */
        public final void m253497a(@NotNull Marker it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Marker marker) {
            m253497a(marker);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.x1$h0 */
    public static final class h0 extends Lambda implements Function1<Marker, Unit> {

        /* renamed from: d */
        public static final h0 f331550d = new h0();

        public h0() {
            super(1);
        }

        /* renamed from: a */
        public final void m253498a(@NotNull Marker it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Marker marker) {
            m253498a(marker);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/y1;", "Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;J)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$h1 */
    public static final class h1 extends Lambda implements Function2<C80228y1, C21061g, Unit> {

        /* renamed from: d */
        public static final h1 f331551d = new h1();

        public h1() {
            super(2);
        }

        /* renamed from: a */
        public final void m253499a(@NotNull C80228y1 update, long j14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getMarker().setAnchor(C21061g.m61896m(j14), C21061g.m61897n(j14));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, C21061g c21061g) {
            m253499a(c80228y1, c21061g.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.x1$i */
    public static final class i extends Lambda implements Function1<Marker, Unit> {

        /* renamed from: d */
        public static final i f331552d = new i();

        public i() {
            super(1);
        }

        /* renamed from: a */
        public final void m253500a(@NotNull Marker it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Marker marker) {
            m253500a(marker);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.x1$i0 */
    public static final class i0 extends Lambda implements Function1<Marker, Unit> {

        /* renamed from: d */
        public static final i0 f331553d = new i0();

        public i0() {
            super(1);
        }

        /* renamed from: a */
        public final void m253501a(@NotNull Marker it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Marker marker) {
            m253501a(marker);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/y1;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;Z)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$i1 */
    public static final class i1 extends Lambda implements Function2<C80228y1, Boolean, Unit> {

        /* renamed from: d */
        public static final i1 f331554d = new i1();

        public i1() {
            super(2);
        }

        /* renamed from: a */
        public final void m253502a(@NotNull C80228y1 update, boolean z14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getMarker().setDraggable(z14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, Boolean bool) {
            m253502a(c80228y1, bool.booleanValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lwp3/y1;", "g", "()Lwp3/y1;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$j */
    public static final class j extends Lambda implements Function0<C80228y1> {

        /* renamed from: A */
        public final /* synthetic */ Function3<Marker, InterfaceC3048a, Integer, Unit> f331555A;

        /* renamed from: d */
        public final /* synthetic */ C80231z1 f331556d;

        /* renamed from: e */
        public final /* synthetic */ int f331557e;

        /* renamed from: f */
        public final /* synthetic */ View f331558f;

        /* renamed from: g */
        public final /* synthetic */ PinConfig f331559g;

        /* renamed from: h */
        public final /* synthetic */ String f331560h;

        /* renamed from: i */
        public final /* synthetic */ float f331561i;

        /* renamed from: j */
        public final /* synthetic */ long f331562j;

        /* renamed from: k */
        public final /* synthetic */ boolean f331563k;

        /* renamed from: l */
        public final /* synthetic */ boolean f331564l;

        /* renamed from: m */
        public final /* synthetic */ long f331565m;

        /* renamed from: n */
        public final /* synthetic */ float f331566n;

        /* renamed from: o */
        public final /* synthetic */ String f331567o;

        /* renamed from: p */
        public final /* synthetic */ String f331568p;

        /* renamed from: q */
        public final /* synthetic */ boolean f331569q;

        /* renamed from: r */
        public final /* synthetic */ float f331570r;

        /* renamed from: s */
        public final /* synthetic */ MapApplier f331571s;

        /* renamed from: t */
        public final /* synthetic */ Object f331572t;

        /* renamed from: u */
        public final /* synthetic */ AbstractC3050c f331573u;

        /* renamed from: v */
        public final /* synthetic */ Function1<Marker, Boolean> f331574v;

        /* renamed from: w */
        public final /* synthetic */ Function1<Marker, Unit> f331575w;

        /* renamed from: x */
        public final /* synthetic */ Function1<Marker, Unit> f331576x;

        /* renamed from: y */
        public final /* synthetic */ Function1<Marker, Unit> f331577y;

        /* renamed from: z */
        public final /* synthetic */ Function3<Marker, InterfaceC3048a, Integer, Unit> f331578z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(C80231z1 c80231z1, int i14, View view, PinConfig pinConfig, String str, float f14, long j14, boolean z14, boolean z15, long j15, float f15, String str2, String str3, boolean z16, float f16, MapApplier mapApplier, Object obj, AbstractC3050c abstractC3050c, Function1<? super Marker, Boolean> function1, Function1<? super Marker, Unit> function12, Function1<? super Marker, Unit> function13, Function1<? super Marker, Unit> function14, Function3<? super Marker, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super Marker, ? super InterfaceC3048a, ? super Integer, Unit> function32) {
            super(0);
            this.f331556d = c80231z1;
            this.f331557e = i14;
            this.f331558f = view;
            this.f331559g = pinConfig;
            this.f331560h = str;
            this.f331561i = f14;
            this.f331562j = j14;
            this.f331563k = z14;
            this.f331564l = z15;
            this.f331565m = j15;
            this.f331566n = f15;
            this.f331567o = str2;
            this.f331568p = str3;
            this.f331569q = z16;
            this.f331570r = f16;
            this.f331571s = mapApplier;
            this.f331572t = obj;
            this.f331573u = abstractC3050c;
            this.f331574v = function1;
            this.f331575w = function12;
            this.f331576x = function13;
            this.f331577y = function14;
            this.f331578z = function3;
            this.f331555A = function32;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C80228y1 invoke() {
            GoogleMap map;
            Marker markerAddMarker;
            AdvancedMarkerOptions advancedMarkerOptionsCollisionBehavior = new AdvancedMarkerOptions().position(this.f331556d.m253555b()).collisionBehavior(this.f331557e);
            Intrinsics.checkNotNullExpressionValue(advancedMarkerOptionsCollisionBehavior, "collisionBehavior(...)");
            View view = this.f331558f;
            if (view != null) {
                advancedMarkerOptionsCollisionBehavior.iconView(view);
            } else {
                PinConfig pinConfig = this.f331559g;
                if (pinConfig != null) {
                    advancedMarkerOptionsCollisionBehavior.icon(BitmapDescriptorFactory.fromPinConfig(pinConfig));
                }
            }
            advancedMarkerOptionsCollisionBehavior.contentDescription(this.f331560h);
            advancedMarkerOptionsCollisionBehavior.alpha(this.f331561i);
            advancedMarkerOptionsCollisionBehavior.anchor(C21061g.m61896m(this.f331562j), C21061g.m61897n(this.f331562j));
            advancedMarkerOptionsCollisionBehavior.draggable(this.f331563k);
            advancedMarkerOptionsCollisionBehavior.flat(this.f331564l);
            advancedMarkerOptionsCollisionBehavior.infoWindowAnchor(C21061g.m61896m(this.f331565m), C21061g.m61897n(this.f331565m));
            advancedMarkerOptionsCollisionBehavior.position(this.f331556d.m253555b());
            advancedMarkerOptionsCollisionBehavior.rotation(this.f331566n);
            advancedMarkerOptionsCollisionBehavior.snippet(this.f331567o);
            advancedMarkerOptionsCollisionBehavior.title(this.f331568p);
            advancedMarkerOptionsCollisionBehavior.visible(this.f331569q);
            advancedMarkerOptionsCollisionBehavior.zIndex(this.f331570r);
            MapApplier mapApplier = this.f331571s;
            if (mapApplier == null || (map = mapApplier.getMap()) == null || (markerAddMarker = map.addMarker(advancedMarkerOptionsCollisionBehavior)) == null) {
                throw new IllegalStateException("Error adding marker");
            }
            markerAddMarker.setTag(this.f331572t);
            return new C80228y1(this.f331573u, markerAddMarker, this.f331556d, this.f331574v, this.f331575w, this.f331576x, this.f331577y, this.f331578z, this.f331555A);
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.x1$j0 */
    public static final class j0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Object[] f331579d;

        /* renamed from: e */
        public final /* synthetic */ C80231z1 f331580e;

        /* renamed from: f */
        public final /* synthetic */ String f331581f;

        /* renamed from: g */
        public final /* synthetic */ float f331582g;

        /* renamed from: h */
        public final /* synthetic */ long f331583h;

        /* renamed from: i */
        public final /* synthetic */ boolean f331584i;

        /* renamed from: j */
        public final /* synthetic */ boolean f331585j;

        /* renamed from: k */
        public final /* synthetic */ long f331586k;

        /* renamed from: l */
        public final /* synthetic */ float f331587l;

        /* renamed from: m */
        public final /* synthetic */ String f331588m;

        /* renamed from: n */
        public final /* synthetic */ Object f331589n;

        /* renamed from: o */
        public final /* synthetic */ String f331590o;

        /* renamed from: p */
        public final /* synthetic */ boolean f331591p;

        /* renamed from: q */
        public final /* synthetic */ float f331592q;

        /* renamed from: r */
        public final /* synthetic */ Function1<Marker, Boolean> f331593r;

        /* renamed from: s */
        public final /* synthetic */ Function1<Marker, Unit> f331594s;

        /* renamed from: t */
        public final /* synthetic */ Function1<Marker, Unit> f331595t;

        /* renamed from: u */
        public final /* synthetic */ Function1<Marker, Unit> f331596u;

        /* renamed from: v */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f331597v;

        /* renamed from: w */
        public final /* synthetic */ int f331598w;

        /* renamed from: x */
        public final /* synthetic */ int f331599x;

        /* renamed from: y */
        public final /* synthetic */ int f331600y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j0(Object[] objArr, C80231z1 c80231z1, String str, float f14, long j14, boolean z14, boolean z15, long j15, float f15, String str2, Object obj, String str3, boolean z16, float f16, Function1<? super Marker, Boolean> function1, Function1<? super Marker, Unit> function12, Function1<? super Marker, Unit> function13, Function1<? super Marker, Unit> function14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15, int i16) {
            super(2);
            this.f331579d = objArr;
            this.f331580e = c80231z1;
            this.f331581f = str;
            this.f331582g = f14;
            this.f331583h = j14;
            this.f331584i = z14;
            this.f331585j = z15;
            this.f331586k = j15;
            this.f331587l = f15;
            this.f331588m = str2;
            this.f331589n = obj;
            this.f331590o = str3;
            this.f331591p = z16;
            this.f331592q = f16;
            this.f331593r = function1;
            this.f331594s = function12;
            this.f331595t = function13;
            this.f331596u = function14;
            this.f331597v = function2;
            this.f331598w = i14;
            this.f331599x = i15;
            this.f331600y = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            Object[] objArr = this.f331579d;
            C80225x1.m253474c(Arrays.copyOf(objArr, objArr.length), this.f331580e, this.f331581f, this.f331582g, this.f331583h, this.f331584i, this.f331585j, this.f331586k, this.f331587l, this.f331588m, this.f331589n, this.f331590o, this.f331591p, this.f331592q, this.f331593r, this.f331594s, this.f331595t, this.f331596u, this.f331597v, interfaceC3048a, C53512x1.m167679a(this.f331598w | 1), C53512x1.m167679a(this.f331599x), this.f331600y);
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.x1$j1 */
    public static final class j1 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C80231z1 f331601d;

        /* renamed from: e */
        public final /* synthetic */ String f331602e;

        /* renamed from: f */
        public final /* synthetic */ float f331603f;

        /* renamed from: g */
        public final /* synthetic */ long f331604g;

        /* renamed from: h */
        public final /* synthetic */ boolean f331605h;

        /* renamed from: i */
        public final /* synthetic */ boolean f331606i;

        /* renamed from: j */
        public final /* synthetic */ BitmapDescriptor f331607j;

        /* renamed from: k */
        public final /* synthetic */ long f331608k;

        /* renamed from: l */
        public final /* synthetic */ float f331609l;

        /* renamed from: m */
        public final /* synthetic */ String f331610m;

        /* renamed from: n */
        public final /* synthetic */ Object f331611n;

        /* renamed from: o */
        public final /* synthetic */ String f331612o;

        /* renamed from: p */
        public final /* synthetic */ boolean f331613p;

        /* renamed from: q */
        public final /* synthetic */ float f331614q;

        /* renamed from: r */
        public final /* synthetic */ Function1<Marker, Boolean> f331615r;

        /* renamed from: s */
        public final /* synthetic */ Function1<Marker, Unit> f331616s;

        /* renamed from: t */
        public final /* synthetic */ Function1<Marker, Unit> f331617t;

        /* renamed from: u */
        public final /* synthetic */ Function1<Marker, Unit> f331618u;

        /* renamed from: v */
        public final /* synthetic */ Function3<Marker, InterfaceC3048a, Integer, Unit> f331619v;

        /* renamed from: w */
        public final /* synthetic */ Function3<Marker, InterfaceC3048a, Integer, Unit> f331620w;

        /* renamed from: x */
        public final /* synthetic */ int f331621x;

        /* renamed from: y */
        public final /* synthetic */ int f331622y;

        /* renamed from: z */
        public final /* synthetic */ int f331623z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j1(C80231z1 c80231z1, String str, float f14, long j14, boolean z14, boolean z15, BitmapDescriptor bitmapDescriptor, long j15, float f15, String str2, Object obj, String str3, boolean z16, float f16, Function1<? super Marker, Boolean> function1, Function1<? super Marker, Unit> function12, Function1<? super Marker, Unit> function13, Function1<? super Marker, Unit> function14, Function3<? super Marker, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super Marker, ? super InterfaceC3048a, ? super Integer, Unit> function32, int i14, int i15, int i16) {
            super(2);
            this.f331601d = c80231z1;
            this.f331602e = str;
            this.f331603f = f14;
            this.f331604g = j14;
            this.f331605h = z14;
            this.f331606i = z15;
            this.f331607j = bitmapDescriptor;
            this.f331608k = j15;
            this.f331609l = f15;
            this.f331610m = str2;
            this.f331611n = obj;
            this.f331612o = str3;
            this.f331613p = z16;
            this.f331614q = f16;
            this.f331615r = function1;
            this.f331616s = function12;
            this.f331617t = function13;
            this.f331618u = function14;
            this.f331619v = function3;
            this.f331620w = function32;
            this.f331621x = i14;
            this.f331622y = i15;
            this.f331623z = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C80225x1.m253475d(this.f331601d, this.f331602e, this.f331603f, this.f331604g, this.f331605h, this.f331606i, this.f331607j, this.f331608k, this.f331609l, this.f331610m, this.f331611n, this.f331612o, this.f331613p, this.f331614q, this.f331615r, this.f331616s, this.f331617t, this.f331618u, this.f331619v, this.f331620w, interfaceC3048a, C53512x1.m167679a(this.f331621x | 1), C53512x1.m167679a(this.f331622y), this.f331623z);
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/y1;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;Z)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$k */
    public static final class k extends Lambda implements Function2<C80228y1, Boolean, Unit> {

        /* renamed from: d */
        public static final k f331624d = new k();

        public k() {
            super(2);
        }

        /* renamed from: a */
        public final void m253504a(@NotNull C80228y1 update, boolean z14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getMarker().setFlat(z14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, Boolean bool) {
            m253504a(c80228y1, bool.booleanValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$k0 */
    public static final class k0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f331625d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k0(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(2);
            this.f331625d = function2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(398603897, i14, -1, "com.google.maps.android.compose.MarkerComposable.<anonymous> (Marker.kt:298)");
            }
            this.f331625d.invoke(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: Composables.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0007\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u000e\b\u0001\u0010\u0003\u0018\u0001*\u0006\u0012\u0002\b\u00030\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"", "T", "Ln0/e;", "E", "invoke", "()Ljava/lang/Object;", "androidx/compose/runtime/ComposablesKt$ComposeNode$1", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: wp3.x1$k1 */
    public static final class k1 extends Lambda implements Function0<C80228y1> {

        /* renamed from: d */
        public final /* synthetic */ Function0 f331626d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k1(Function0 function0) {
            super(0);
            this.f331626d = function0;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, wp3.y1] */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final C80228y1 invoke() {
            return this.f331626d.invoke();
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/y1;", "Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;J)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$l */
    public static final class l extends Lambda implements Function2<C80228y1, C21061g, Unit> {

        /* renamed from: d */
        public static final l f331627d = new l();

        public l() {
            super(2);
        }

        /* renamed from: a */
        public final void m253505a(@NotNull C80228y1 update, long j14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getMarker().setInfoWindowAnchor(C21061g.m61896m(j14), C21061g.m61897n(j14));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, C21061g c21061g) {
            m253505a(c80228y1, c21061g.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.x1$l0 */
    public static final class l0 extends Lambda implements Function1<Marker, Boolean> {

        /* renamed from: d */
        public static final l0 f331628d = new l0();

        public l0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull Marker it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.FALSE;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lwp3/z1;", "g", "()Lwp3/z1;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$l1 */
    public static final class l1 extends Lambda implements Function0<C80231z1> {

        /* renamed from: d */
        public final /* synthetic */ LatLng f331629d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l1(LatLng latLng) {
            super(0);
            this.f331629d = latLng;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C80231z1 invoke() {
            return new C80231z1(this.f331629d);
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/y1;", "Lcom/google/android/gms/maps/model/LatLng;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;Lcom/google/android/gms/maps/model/LatLng;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$m */
    public static final class m extends Lambda implements Function2<C80228y1, LatLng, Unit> {

        /* renamed from: d */
        public static final m f331630d = new m();

        public m() {
            super(2);
        }

        /* renamed from: a */
        public final void m253508a(@NotNull C80228y1 update, @NotNull LatLng it) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            Intrinsics.checkNotNullParameter(it, "it");
            update.getMarker().setPosition(it);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, LatLng latLng) {
            m253508a(c80228y1, latLng);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.x1$m0 */
    public static final class m0 extends Lambda implements Function1<Marker, Unit> {

        /* renamed from: d */
        public static final m0 f331631d = new m0();

        public m0() {
            super(1);
        }

        /* renamed from: a */
        public final void m253509a(@NotNull Marker it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Marker marker) {
            m253509a(marker);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/y1;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;F)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$n */
    public static final class n extends Lambda implements Function2<C80228y1, Float, Unit> {

        /* renamed from: d */
        public static final n f331632d = new n();

        public n() {
            super(2);
        }

        /* renamed from: a */
        public final void m253510a(@NotNull C80228y1 update, float f14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getMarker().setRotation(f14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, Float f14) {
            m253510a(c80228y1, f14.floatValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.x1$n0 */
    public static final class n0 extends Lambda implements Function1<Marker, Unit> {

        /* renamed from: d */
        public static final n0 f331633d = new n0();

        public n0() {
            super(1);
        }

        /* renamed from: a */
        public final void m253511a(@NotNull Marker it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Marker marker) {
            m253511a(marker);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/y1;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;Ljava/lang/String;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$o */
    public static final class o extends Lambda implements Function2<C80228y1, String, Unit> {

        /* renamed from: d */
        public static final o f331634d = new o();

        public o() {
            super(2);
        }

        /* renamed from: a */
        public final void m253512a(@NotNull C80228y1 update, String str) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getMarker().setSnippet(str);
            if (update.getMarker().isInfoWindowShown()) {
                update.getMarker().showInfoWindow();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, String str) {
            m253512a(c80228y1, str);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.x1$o0 */
    public static final class o0 extends Lambda implements Function1<Marker, Unit> {

        /* renamed from: d */
        public static final o0 f331635d = new o0();

        public o0() {
            super(1);
        }

        /* renamed from: a */
        public final void m253513a(@NotNull Marker it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Marker marker) {
            m253513a(marker);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/y1;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;Ljava/lang/Object;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$p */
    public static final class p extends Lambda implements Function2<C80228y1, Object, Unit> {

        /* renamed from: d */
        public static final p f331636d = new p();

        public p() {
            super(2);
        }

        /* renamed from: a */
        public final void m253514a(@NotNull C80228y1 update, Object obj) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getMarker().setTag(obj);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, Object obj) {
            m253514a(c80228y1, obj);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lwp3/y1;", "g", "()Lwp3/y1;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: wp3.x1$p0 */
    public static final class p0 extends Lambda implements Function0<C80228y1> {

        /* renamed from: d */
        public final /* synthetic */ MapApplier f331637d;

        /* renamed from: e */
        public final /* synthetic */ Object f331638e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC3050c f331639f;

        /* renamed from: g */
        public final /* synthetic */ C80231z1 f331640g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Marker, Boolean> f331641h;

        /* renamed from: i */
        public final /* synthetic */ Function1<Marker, Unit> f331642i;

        /* renamed from: j */
        public final /* synthetic */ Function1<Marker, Unit> f331643j;

        /* renamed from: k */
        public final /* synthetic */ Function1<Marker, Unit> f331644k;

        /* renamed from: l */
        public final /* synthetic */ Function3<Marker, InterfaceC3048a, Integer, Unit> f331645l;

        /* renamed from: m */
        public final /* synthetic */ Function3<Marker, InterfaceC3048a, Integer, Unit> f331646m;

        /* renamed from: n */
        public final /* synthetic */ String f331647n;

        /* renamed from: o */
        public final /* synthetic */ float f331648o;

        /* renamed from: p */
        public final /* synthetic */ long f331649p;

        /* renamed from: q */
        public final /* synthetic */ boolean f331650q;

        /* renamed from: r */
        public final /* synthetic */ boolean f331651r;

        /* renamed from: s */
        public final /* synthetic */ BitmapDescriptor f331652s;

        /* renamed from: t */
        public final /* synthetic */ long f331653t;

        /* renamed from: u */
        public final /* synthetic */ float f331654u;

        /* renamed from: v */
        public final /* synthetic */ String f331655v;

        /* renamed from: w */
        public final /* synthetic */ String f331656w;

        /* renamed from: x */
        public final /* synthetic */ boolean f331657x;

        /* renamed from: y */
        public final /* synthetic */ float f331658y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public p0(MapApplier mapApplier, Object obj, AbstractC3050c abstractC3050c, C80231z1 c80231z1, Function1<? super Marker, Boolean> function1, Function1<? super Marker, Unit> function12, Function1<? super Marker, Unit> function13, Function1<? super Marker, Unit> function14, Function3<? super Marker, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super Marker, ? super InterfaceC3048a, ? super Integer, Unit> function32, String str, float f14, long j14, boolean z14, boolean z15, BitmapDescriptor bitmapDescriptor, long j15, float f15, String str2, String str3, boolean z16, float f16) {
            super(0);
            this.f331637d = mapApplier;
            this.f331638e = obj;
            this.f331639f = abstractC3050c;
            this.f331640g = c80231z1;
            this.f331641h = function1;
            this.f331642i = function12;
            this.f331643j = function13;
            this.f331644k = function14;
            this.f331645l = function3;
            this.f331646m = function32;
            this.f331647n = str;
            this.f331648o = f14;
            this.f331649p = j14;
            this.f331650q = z14;
            this.f331651r = z15;
            this.f331652s = bitmapDescriptor;
            this.f331653t = j15;
            this.f331654u = f15;
            this.f331655v = str2;
            this.f331656w = str3;
            this.f331657x = z16;
            this.f331658y = f16;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C80228y1 invoke() {
            GoogleMap map;
            MapApplier mapApplier = this.f331637d;
            if (mapApplier != null && (map = mapApplier.getMap()) != null) {
                String str = this.f331647n;
                float f14 = this.f331648o;
                long j14 = this.f331649p;
                boolean z14 = this.f331650q;
                boolean z15 = this.f331651r;
                BitmapDescriptor bitmapDescriptor = this.f331652s;
                long j15 = this.f331653t;
                C80231z1 c80231z1 = this.f331640g;
                float f15 = this.f331654u;
                String str2 = this.f331655v;
                String str3 = this.f331656w;
                boolean z16 = this.f331657x;
                float f16 = this.f331658y;
                MarkerOptions markerOptions = new MarkerOptions();
                markerOptions.contentDescription(str);
                markerOptions.alpha(f14);
                markerOptions.anchor(C21061g.m61896m(j14), C21061g.m61897n(j14));
                markerOptions.draggable(z14);
                markerOptions.flat(z15);
                markerOptions.icon(bitmapDescriptor);
                markerOptions.infoWindowAnchor(C21061g.m61896m(j15), C21061g.m61897n(j15));
                markerOptions.position(c80231z1.m253555b());
                markerOptions.rotation(f15);
                markerOptions.snippet(str2);
                markerOptions.title(str3);
                markerOptions.visible(z16);
                markerOptions.zIndex(f16);
                Marker markerAddMarker = map.addMarker(markerOptions);
                if (markerAddMarker != null) {
                    markerAddMarker.setTag(this.f331638e);
                    return new C80228y1(this.f331639f, markerAddMarker, this.f331640g, this.f331641h, this.f331642i, this.f331643j, this.f331644k, this.f331645l, this.f331646m);
                }
            }
            throw new IllegalStateException("Error adding marker");
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/y1;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;Ljava/lang/String;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$q */
    public static final class q extends Lambda implements Function2<C80228y1, String, Unit> {

        /* renamed from: d */
        public static final q f331659d = new q();

        public q() {
            super(2);
        }

        /* renamed from: a */
        public final void m253516a(@NotNull C80228y1 update, String str) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getMarker().setTitle(str);
            if (update.getMarker().isInfoWindowShown()) {
                update.getMarker().showInfoWindow();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, String str) {
            m253516a(c80228y1, str);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/y1;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;Z)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$q0 */
    public static final class q0 extends Lambda implements Function2<C80228y1, Boolean, Unit> {

        /* renamed from: d */
        public static final q0 f331660d = new q0();

        public q0() {
            super(2);
        }

        /* renamed from: a */
        public final void m253517a(@NotNull C80228y1 update, boolean z14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getMarker().setFlat(z14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, Boolean bool) {
            m253517a(c80228y1, bool.booleanValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/y1;", "Lcom/google/android/gms/maps/model/PinConfig;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;Lcom/google/android/gms/maps/model/PinConfig;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$r */
    public static final class r extends Lambda implements Function2<C80228y1, PinConfig, Unit> {

        /* renamed from: d */
        public final /* synthetic */ View f331661d;

        /* renamed from: e */
        public final /* synthetic */ PinConfig f331662e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(View view, PinConfig pinConfig) {
            super(2);
            this.f331661d = view;
            this.f331662e = pinConfig;
        }

        /* renamed from: a */
        public final void m253518a(@NotNull C80228y1 update, PinConfig pinConfig) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            if (this.f331661d == null) {
                Marker marker = update.getMarker();
                PinConfig pinConfig2 = this.f331662e;
                marker.setIcon(pinConfig2 != null ? BitmapDescriptorFactory.fromPinConfig(pinConfig2) : null);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, PinConfig pinConfig) {
            m253518a(c80228y1, pinConfig);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/y1;", "Lcom/google/android/gms/maps/model/BitmapDescriptor;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;Lcom/google/android/gms/maps/model/BitmapDescriptor;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$r0 */
    public static final class r0 extends Lambda implements Function2<C80228y1, BitmapDescriptor, Unit> {

        /* renamed from: d */
        public static final r0 f331663d = new r0();

        public r0() {
            super(2);
        }

        /* renamed from: a */
        public final void m253519a(@NotNull C80228y1 update, BitmapDescriptor bitmapDescriptor) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getMarker().setIcon(bitmapDescriptor);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, BitmapDescriptor bitmapDescriptor) {
            m253519a(c80228y1, bitmapDescriptor);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/y1;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;Z)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$s */
    public static final class s extends Lambda implements Function2<C80228y1, Boolean, Unit> {

        /* renamed from: d */
        public static final s f331664d = new s();

        public s() {
            super(2);
        }

        /* renamed from: a */
        public final void m253520a(@NotNull C80228y1 update, boolean z14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getMarker().setVisible(z14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, Boolean bool) {
            m253520a(c80228y1, bool.booleanValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/y1;", "Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;J)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$s0 */
    public static final class s0 extends Lambda implements Function2<C80228y1, C21061g, Unit> {

        /* renamed from: d */
        public static final s0 f331665d = new s0();

        public s0() {
            super(2);
        }

        /* renamed from: a */
        public final void m253521a(@NotNull C80228y1 update, long j14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getMarker().setInfoWindowAnchor(C21061g.m61896m(j14), C21061g.m61897n(j14));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, C21061g c21061g) {
            m253521a(c80228y1, c21061g.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/y1;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;F)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$t */
    public static final class t extends Lambda implements Function2<C80228y1, Float, Unit> {

        /* renamed from: d */
        public static final t f331666d = new t();

        public t() {
            super(2);
        }

        /* renamed from: a */
        public final void m253522a(@NotNull C80228y1 update, float f14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getMarker().setZIndex(f14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, Float f14) {
            m253522a(c80228y1, f14.floatValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/y1;", "Lcom/google/android/gms/maps/model/LatLng;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;Lcom/google/android/gms/maps/model/LatLng;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$t0 */
    public static final class t0 extends Lambda implements Function2<C80228y1, LatLng, Unit> {

        /* renamed from: d */
        public static final t0 f331667d = new t0();

        public t0() {
            super(2);
        }

        /* renamed from: a */
        public final void m253523a(@NotNull C80228y1 update, @NotNull LatLng it) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            Intrinsics.checkNotNullParameter(it, "it");
            update.getMarker().setPosition(it);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, LatLng latLng) {
            m253523a(c80228y1, latLng);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Lwp3/y1;", "Lkotlin/Function1;", "Lcom/google/android/gms/maps/model/Marker;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;Lkotlin/jvm/functions/Function1;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$u */
    public static final class u extends Lambda implements Function2<C80228y1, Function1<? super Marker, ? extends Boolean>, Unit> {

        /* renamed from: d */
        public static final u f331668d = new u();

        public u() {
            super(2);
        }

        /* renamed from: a */
        public final void m253524a(@NotNull C80228y1 update, @NotNull Function1<? super Marker, Boolean> it) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            Intrinsics.checkNotNullParameter(it, "it");
            update.m253551r(it);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, Function1<? super Marker, ? extends Boolean> function1) {
            m253524a(c80228y1, function1);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/y1;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;F)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$u0 */
    public static final class u0 extends Lambda implements Function2<C80228y1, Float, Unit> {

        /* renamed from: d */
        public static final u0 f331669d = new u0();

        public u0() {
            super(2);
        }

        /* renamed from: a */
        public final void m253525a(@NotNull C80228y1 update, float f14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getMarker().setRotation(f14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, Float f14) {
            m253525a(c80228y1, f14.floatValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lwp3/y1;", "Lkotlin/Function1;", "Lcom/google/android/gms/maps/model/Marker;", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;Lkotlin/jvm/functions/Function1;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$v */
    public static final class v extends Lambda implements Function2<C80228y1, Function1<? super Marker, ? extends Unit>, Unit> {

        /* renamed from: d */
        public static final v f331670d = new v();

        public v() {
            super(2);
        }

        /* renamed from: a */
        public final void m253526a(@NotNull C80228y1 update, @NotNull Function1<? super Marker, Unit> it) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            Intrinsics.checkNotNullParameter(it, "it");
            update.m253548o(it);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, Function1<? super Marker, ? extends Unit> function1) {
            m253526a(c80228y1, function1);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/y1;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;Ljava/lang/String;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$v0 */
    public static final class v0 extends Lambda implements Function2<C80228y1, String, Unit> {

        /* renamed from: d */
        public static final v0 f331671d = new v0();

        public v0() {
            super(2);
        }

        /* renamed from: a */
        public final void m253527a(@NotNull C80228y1 update, String str) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getMarker().setSnippet(str);
            if (update.getMarker().isInfoWindowShown()) {
                update.getMarker().showInfoWindow();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, String str) {
            m253527a(c80228y1, str);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lwp3/y1;", "Lkotlin/Function1;", "Lcom/google/android/gms/maps/model/Marker;", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;Lkotlin/jvm/functions/Function1;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$w */
    public static final class w extends Lambda implements Function2<C80228y1, Function1<? super Marker, ? extends Unit>, Unit> {

        /* renamed from: d */
        public static final w f331672d = new w();

        public w() {
            super(2);
        }

        /* renamed from: a */
        public final void m253528a(@NotNull C80228y1 update, @NotNull Function1<? super Marker, Unit> it) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            Intrinsics.checkNotNullParameter(it, "it");
            update.m253549p(it);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, Function1<? super Marker, ? extends Unit> function1) {
            m253528a(c80228y1, function1);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/y1;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;Ljava/lang/Object;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$w0 */
    public static final class w0 extends Lambda implements Function2<C80228y1, Object, Unit> {

        /* renamed from: d */
        public static final w0 f331673d = new w0();

        public w0() {
            super(2);
        }

        /* renamed from: a */
        public final void m253529a(@NotNull C80228y1 update, Object obj) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getMarker().setTag(obj);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, Object obj) {
            m253529a(c80228y1, obj);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lwp3/y1;", "Lkotlin/Function1;", "Lcom/google/android/gms/maps/model/Marker;", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;Lkotlin/jvm/functions/Function1;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$x */
    public static final class x extends Lambda implements Function2<C80228y1, Function1<? super Marker, ? extends Unit>, Unit> {

        /* renamed from: d */
        public static final x f331674d = new x();

        public x() {
            super(2);
        }

        /* renamed from: a */
        public final void m253530a(@NotNull C80228y1 update, @NotNull Function1<? super Marker, Unit> it) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            Intrinsics.checkNotNullParameter(it, "it");
            update.m253550q(it);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, Function1<? super Marker, ? extends Unit> function1) {
            m253530a(c80228y1, function1);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/y1;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;Ljava/lang/String;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$x0 */
    public static final class x0 extends Lambda implements Function2<C80228y1, String, Unit> {

        /* renamed from: d */
        public static final x0 f331675d = new x0();

        public x0() {
            super(2);
        }

        /* renamed from: a */
        public final void m253531a(@NotNull C80228y1 update, String str) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getMarker().setTitle(str);
            if (update.getMarker().isInfoWindowShown()) {
                update.getMarker().showInfoWindow();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, String str) {
            m253531a(c80228y1, str);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lwp3/y1;", "Lkotlin/Function1;", "Lcom/google/android/gms/maps/model/Marker;", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;Lkotlin/jvm/functions/Function3;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$y */
    public static final class y extends Lambda implements Function2<C80228y1, Function3<? super Marker, ? super InterfaceC3048a, ? super Integer, ? extends Unit>, Unit> {

        /* renamed from: d */
        public static final y f331676d = new y();

        public y() {
            super(2);
        }

        /* renamed from: a */
        public final void m253532a(@NotNull C80228y1 update, Function3<? super Marker, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.m253546m(function3);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, Function3<? super Marker, ? super InterfaceC3048a, ? super Integer, ? extends Unit> function3) {
            m253532a(c80228y1, function3);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/y1;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;Z)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$y0 */
    public static final class y0 extends Lambda implements Function2<C80228y1, Boolean, Unit> {

        /* renamed from: d */
        public static final y0 f331677d = new y0();

        public y0() {
            super(2);
        }

        /* renamed from: a */
        public final void m253533a(@NotNull C80228y1 update, boolean z14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getMarker().setVisible(z14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, Boolean bool) {
            m253533a(c80228y1, bool.booleanValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lwp3/y1;", "Lkotlin/Function1;", "Lcom/google/android/gms/maps/model/Marker;", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;Lkotlin/jvm/functions/Function3;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$z */
    public static final class z extends Lambda implements Function2<C80228y1, Function3<? super Marker, ? super InterfaceC3048a, ? super Integer, ? extends Unit>, Unit> {

        /* renamed from: d */
        public static final z f331678d = new z();

        public z() {
            super(2);
        }

        /* renamed from: a */
        public final void m253534a(@NotNull C80228y1 update, Function3<? super Marker, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.m253547n(function3);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, Function3<? super Marker, ? super InterfaceC3048a, ? super Integer, ? extends Unit> function3) {
            m253534a(c80228y1, function3);
            return Unit.f159932a;
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/y1;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/y1;F)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.x1$z0 */
    public static final class z0 extends Lambda implements Function2<C80228y1, Float, Unit> {

        /* renamed from: d */
        public static final z0 f331679d = new z0();

        public z0() {
            super(2);
        }

        /* renamed from: a */
        public final void m253535a(@NotNull C80228y1 update, float f14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getMarker().setZIndex(f14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80228y1 c80228y1, Float f14) {
            m253535a(c80228y1, f14.floatValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:289:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011d  */
    /* JADX WARN: Type inference failed for: r27v10 */
    /* JADX WARN: Type inference failed for: r27v12, types: [int] */
    /* JADX WARN: Type inference failed for: r27v13 */
    /* JADX WARN: Type inference failed for: r27v9 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m253472a(wp3.C80231z1 r40, java.lang.String r41, float r42, long r43, boolean r45, boolean r46, long r47, float r49, java.lang.String r50, java.lang.Object r51, java.lang.String r52, boolean r53, float r54, kotlin.jvm.functions.Function1<? super com.google.android.gms.maps.model.Marker, java.lang.Boolean> r55, kotlin.jvm.functions.Function1<? super com.google.android.gms.maps.model.Marker, kotlin.Unit> r56, kotlin.jvm.functions.Function1<? super com.google.android.gms.maps.model.Marker, kotlin.Unit> r57, kotlin.jvm.functions.Function1<? super com.google.android.gms.maps.model.Marker, kotlin.Unit> r58, com.google.android.gms.maps.model.PinConfig r59, android.view.View r60, int r61, androidx.compose.runtime.InterfaceC3048a r62, int r63, int r64, int r65) {
        /*
            Method dump skipped, instructions count: 1120
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wp3.C80225x1.m253472a(wp3.z1, java.lang.String, float, long, boolean, boolean, long, float, java.lang.String, java.lang.Object, java.lang.String, boolean, float, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, com.google.android.gms.maps.model.PinConfig, android.view.View, int, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0576  */
    /* JADX WARN: Removed duplicated region for block: B:326:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0133  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m253473b(wp3.C80231z1 r62, java.lang.String r63, float r64, long r65, boolean r67, boolean r68, long r69, float r71, java.lang.String r72, java.lang.Object r73, java.lang.String r74, boolean r75, float r76, kotlin.jvm.functions.Function1<? super com.google.android.gms.maps.model.Marker, java.lang.Boolean> r77, kotlin.jvm.functions.Function1<? super com.google.android.gms.maps.model.Marker, kotlin.Unit> r78, kotlin.jvm.functions.Function1<? super com.google.android.gms.maps.model.Marker, kotlin.Unit> r79, kotlin.jvm.functions.Function1<? super com.google.android.gms.maps.model.Marker, kotlin.Unit> r80, kotlin.jvm.functions.Function3<? super com.google.android.gms.maps.model.Marker, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r81, kotlin.jvm.functions.Function3<? super com.google.android.gms.maps.model.Marker, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r82, com.google.android.gms.maps.model.PinConfig r83, android.view.View r84, int r85, androidx.compose.runtime.InterfaceC3048a r86, int r87, int r88, int r89, int r90) {
        /*
            Method dump skipped, instructions count: 1422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wp3.C80225x1.m253473b(wp3.z1, java.lang.String, float, long, boolean, boolean, long, float, java.lang.String, java.lang.Object, java.lang.String, boolean, float, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, com.google.android.gms.maps.model.PinConfig, android.view.View, int, androidx.compose.runtime.a, int, int, int, int):void");
    }

    /* renamed from: c */
    public static final void m253474c(@NotNull Object[] keys, C80231z1 c80231z1, String str, float f14, long j14, boolean z14, boolean z15, long j15, float f15, String str2, Object obj, String str3, boolean z16, float f16, Function1<? super Marker, Boolean> function1, Function1<? super Marker, Unit> function12, Function1<? super Marker, Unit> function13, Function1<? super Marker, Unit> function14, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, int i14, int i15, int i16) {
        C80231z1 c80231z1M253478g;
        int i17;
        Intrinsics.checkNotNullParameter(keys, "keys");
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(228528826);
        if ((i16 & 2) != 0) {
            c80231z1M253478g = m253478g(null, null, interfaceC3048aMo12172C, 0, 3);
            i17 = i14 & (-113);
        } else {
            c80231z1M253478g = c80231z1;
            i17 = i14;
        }
        String str4 = (i16 & 4) != 0 ? "" : str;
        float f17 = (i16 & 8) != 0 ? 1.0f : f14;
        long jM61909a = (i16 & 16) != 0 ? C21062h.m61909a(0.5f, 1.0f) : j14;
        boolean z17 = (i16 & 32) != 0 ? false : z14;
        boolean z18 = (i16 & 64) == 0 ? z15 : false;
        long jM61909a2 = (i16 & 128) != 0 ? C21062h.m61909a(0.5f, 0.0f) : j15;
        float f18 = (i16 & 256) != 0 ? 0.0f : f15;
        String str5 = (i16 & 512) != 0 ? null : str2;
        Object obj2 = (i16 & 1024) != 0 ? null : obj;
        String str6 = (i16 & 2048) != 0 ? null : str3;
        boolean z19 = (i16 & 4096) != 0 ? true : z16;
        float f19 = (i16 & Segment.SIZE) != 0 ? 0.0f : f16;
        Function1<? super Marker, Boolean> function15 = (i16 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? f0.f331544d : function1;
        Function1<? super Marker, Unit> function16 = (32768 & i16) != 0 ? g0.f331547d : function12;
        Function1<? super Marker, Unit> function17 = (65536 & i16) != 0 ? h0.f331550d : function13;
        Function1<? super Marker, Unit> function18 = (131072 & i16) != 0 ? i0.f331553d : function14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(228528826, i17, i15, "com.google.maps.android.compose.MarkerComposable (Marker.kt:297)");
        }
        float f24 = f17;
        boolean z24 = z18;
        C80231z1 c80231z12 = c80231z1M253478g;
        String str7 = str4;
        String str8 = str5;
        boolean z25 = z17;
        float f25 = f18;
        long j16 = jM61909a;
        long j17 = jM61909a2;
        m253475d(c80231z12, str7, f24, j16, z25, z24, C80162d2.m253308c(Arrays.copyOf(keys, keys.length), C76975c.m241305b(interfaceC3048aMo12172C, 398603897, true, new k0(content)), interfaceC3048aMo12172C, 56), j17, f25, str8, obj2, str6, z19, f19, function15, function16, function17, function18, null, null, interfaceC3048aMo12172C, ((i17 >> 3) & 524286) | (i17 & 29360128) | (234881024 & i17) | (1879048192 & i17), (i15 & 112) | 8 | (i15 & 896) | (i15 & 7168) | (57344 & i15) | (458752 & i15) | (3670016 & i15) | (29360128 & i15), 786432);
        float f26 = f19;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new j0(keys, c80231z12, str7, f24, j16, z25, z24, j17, f25, str8, obj2, str6, z19, f26, function15, function16, function17, function18, content, i14, i15, i16));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:306:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0134  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m253475d(wp3.C80231z1 r57, java.lang.String r58, float r59, long r60, boolean r62, boolean r63, com.google.android.gms.maps.model.BitmapDescriptor r64, long r65, float r67, java.lang.String r68, java.lang.Object r69, java.lang.String r70, boolean r71, float r72, kotlin.jvm.functions.Function1<? super com.google.android.gms.maps.model.Marker, java.lang.Boolean> r73, kotlin.jvm.functions.Function1<? super com.google.android.gms.maps.model.Marker, kotlin.Unit> r74, kotlin.jvm.functions.Function1<? super com.google.android.gms.maps.model.Marker, kotlin.Unit> r75, kotlin.jvm.functions.Function1<? super com.google.android.gms.maps.model.Marker, kotlin.Unit> r76, kotlin.jvm.functions.Function3<? super com.google.android.gms.maps.model.Marker, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r77, kotlin.jvm.functions.Function3<? super com.google.android.gms.maps.model.Marker, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r78, androidx.compose.runtime.InterfaceC3048a r79, int r80, int r81, int r82) {
        /*
            Method dump skipped, instructions count: 1287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wp3.C80225x1.m253475d(wp3.z1, java.lang.String, float, long, boolean, boolean, com.google.android.gms.maps.model.BitmapDescriptor, long, float, java.lang.String, java.lang.Object, java.lang.String, boolean, float, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    @NotNull
    /* renamed from: g */
    public static final C80231z1 m253478g(String str, LatLng latLng, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12197N(-665345564);
        if ((i15 & 1) != 0) {
            str = null;
        }
        String str2 = str;
        if ((i15 & 2) != 0) {
            latLng = new LatLng(MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-665345564, i14, -1, "com.google.maps.android.compose.rememberMarkerState (Marker.kt:180)");
        }
        InterfaceC81233k<C80231z1, LatLng> interfaceC81233kM253562a = C80231z1.INSTANCE.m253562a();
        Object[] objArr = new Object[0];
        interfaceC3048a.mo12197N(-352808759);
        boolean z14 = (((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(latLng)) || (i14 & 48) == 32;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new l1(latLng);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12221Z();
        C80231z1 c80231z1 = (C80231z1) C81225c.m256795d(objArr, interfaceC81233kM253562a, str2, (Function0) objMo12199O, interfaceC3048a, ((i14 << 6) & 896) | 72, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return c80231z1;
    }
}

package wp3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p723x0.C81234l;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;

/* compiled from: Marker.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0012B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R+\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\u0005R+\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\f8F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\t\u0010\b\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R1\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00118F@@X\u0087\u008e\u0002¢\u0006\u0018\n\u0004\b\u0012\u0010\b\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0012\u0010\u0015R\u001c\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\bR(\u0010!\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001a8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Lwp3/z1;", "", "Lcom/google/android/gms/maps/model/LatLng;", "position", "<init>", "(Lcom/google/android/gms/maps/model/LatLng;)V", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/i1;", "b", "()Lcom/google/android/gms/maps/model/LatLng;", PhoneLaunchActivity.TAG, "", "isDragging", "()Z", "d", "(Z)V", "Lwp3/k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getDragState", "()Lwp3/k;", "(Lwp3/k;)V", "getDragState$annotations", "()V", "dragState", "Ln0/i1;", "Lcom/google/android/gms/maps/model/Marker;", "markerState", "value", "getMarker$maps_compose_release", "()Lcom/google/android/gms/maps/model/Marker;", "e", "(Lcom/google/android/gms/maps/model/Marker;)V", "marker", "maps-compose_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wp3.z1 */
/* loaded from: classes10.dex */
public final class C80231z1 {

    /* renamed from: f */
    public static final int f331696f = 0;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 position;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isDragging;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 dragState;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Marker> markerState;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    @NotNull
    public static final InterfaceC81233k<C80231z1, LatLng> f331697g = C81234l.m256829a(a.f331702d, b.f331703d);

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Lwp3/z1;", "it", "Lcom/google/android/gms/maps/model/LatLng;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Lwp3/z1;)Lcom/google/android/gms/maps/model/LatLng;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.z1$a */
    public static final class a extends Lambda implements Function2<InterfaceC81235m, C80231z1, LatLng> {

        /* renamed from: d */
        public static final a f331702d = new a();

        public a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LatLng invoke(@NotNull InterfaceC81235m Saver, @NotNull C80231z1 it) {
            Intrinsics.checkNotNullParameter(Saver, "$this$Saver");
            Intrinsics.checkNotNullParameter(it, "it");
            return it.m253555b();
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lcom/google/android/gms/maps/model/LatLng;", "it", "Lwp3/z1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/android/gms/maps/model/LatLng;)Lwp3/z1;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.z1$b */
    public static final class b extends Lambda implements Function1<LatLng, C80231z1> {

        /* renamed from: d */
        public static final b f331703d = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C80231z1 invoke(@NotNull LatLng it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new C80231z1(it);
        }
    }

    /* compiled from: Marker.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lwp3/z1$c;", "", "<init>", "()V", "Lx0/k;", "Lwp3/z1;", "Lcom/google/android/gms/maps/model/LatLng;", "Saver", "Lx0/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lx0/k;", "maps-compose_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.z1$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC81233k<C80231z1, LatLng> m253562a() {
            return C80231z1.f331697g;
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C80231z1() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: b */
    public final LatLng m253555b() {
        return (LatLng) this.position.getValue();
    }

    /* renamed from: c */
    public final void m253556c(@NotNull EnumC80184k enumC80184k) {
        Intrinsics.checkNotNullParameter(enumC80184k, "<set-?>");
        this.dragState.setValue(enumC80184k);
    }

    /* renamed from: d */
    public final void m253557d(boolean z14) {
        this.isDragging.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: e */
    public final void m253558e(Marker marker) {
        if (this.markerState.getValue() == null && marker == null) {
            return;
        }
        if (this.markerState.getValue() != null && marker != null) {
            throw new IllegalStateException("MarkerState may only be associated with one Marker at a time.");
        }
        this.markerState.setValue(marker);
    }

    /* renamed from: f */
    public final void m253559f(@NotNull LatLng latLng) {
        Intrinsics.checkNotNullParameter(latLng, "<set-?>");
        this.position.setValue(latLng);
    }

    public C80231z1(@NotNull LatLng position) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.position = C53513x2.m167685f(position, null, 2, null);
        this.isDragging = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        this.dragState = C53513x2.m167685f(EnumC80184k.f331312f, null, 2, null);
        this.markerState = C53513x2.m167685f(null, null, 2, null);
    }

    public /* synthetic */ C80231z1(LatLng latLng, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new LatLng(MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE) : latLng);
    }
}

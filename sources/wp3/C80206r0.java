package wp3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.CameraPosition;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: MapUpdater.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u001f\b\u0000\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR.\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010 \u001a\u0004\u0018\u00010\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R*\u0010\u0005\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"Lwp3/r0;", "Lwp3/j0;", "Lcom/google/android/gms/maps/GoogleMap;", "map", "Lwp3/b;", "cameraPositionState", "", "contentDescription", "Ll2/d;", "density", "Ll2/t;", "layoutDirection", "<init>", "(Lcom/google/android/gms/maps/GoogleMap;Lwp3/b;Ljava/lang/String;Ll2/d;Ll2/t;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/google/android/gms/maps/GoogleMap;", "getMap", "()Lcom/google/android/gms/maps/GoogleMap;", "Ll2/d;", "h", "()Ll2/d;", "p", "(Ll2/d;)V", "Ll2/t;", "i", "()Ll2/t;", "q", "(Ll2/t;)V", "value", "d", "Ljava/lang/String;", "getContentDescription", "()Ljava/lang/String;", "o", "(Ljava/lang/String;)V", "e", "Lwp3/b;", "getCameraPositionState", "()Lwp3/b;", "n", "(Lwp3/b;)V", "maps-compose_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: wp3.r0 */
/* loaded from: classes10.dex */
public final class C80206r0 implements InterfaceC80182j0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final GoogleMap map;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public InterfaceC42755d density;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public EnumC42771t layoutDirection;

    /* renamed from: d, reason: from kotlin metadata */
    public String contentDescription;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public C80151b cameraPositionState;

    public C80206r0(@NotNull GoogleMap map, @NotNull C80151b cameraPositionState, String str, @NotNull InterfaceC42755d density, @NotNull EnumC42771t layoutDirection) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(cameraPositionState, "cameraPositionState");
        Intrinsics.checkNotNullParameter(density, "density");
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        this.map = map;
        this.density = density;
        this.layoutDirection = layoutDirection;
        cameraPositionState.m253283w(map);
        if (str != null) {
            map.setContentDescription(str);
        }
        this.contentDescription = str;
        this.cameraPositionState = cameraPositionState;
    }

    /* renamed from: j */
    public static final void m253441j(C80206r0 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.cameraPositionState.m253285y(false);
        C80151b c80151b = this$0.cameraPositionState;
        CameraPosition cameraPosition = this$0.map.getCameraPosition();
        Intrinsics.checkNotNullExpressionValue(cameraPosition, "getCameraPosition(...)");
        c80151b.m253268B(cameraPosition);
    }

    /* renamed from: k */
    public static final void m253442k(C80206r0 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.cameraPositionState.m253285y(false);
    }

    /* renamed from: l */
    public static final void m253443l(C80206r0 this$0, int i14) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.cameraPositionState.m253281u(EnumC80147a.INSTANCE.m253227a(i14));
        this$0.cameraPositionState.m253285y(true);
    }

    /* renamed from: m */
    public static final void m253444m(C80206r0 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C80151b c80151b = this$0.cameraPositionState;
        CameraPosition cameraPosition = this$0.map.getCameraPosition();
        Intrinsics.checkNotNullExpressionValue(cameraPosition, "getCameraPosition(...)");
        c80151b.m253268B(cameraPosition);
    }

    @Override // wp3.InterfaceC80182j0
    /* renamed from: a */
    public void mo253294a() {
        this.cameraPositionState.m253283w(null);
    }

    @Override // wp3.InterfaceC80182j0
    /* renamed from: b */
    public void mo253295b() {
        this.cameraPositionState.m253283w(null);
    }

    @Override // wp3.InterfaceC80182j0
    /* renamed from: c */
    public void mo253296c() {
        this.map.setOnCameraIdleListener(new GoogleMap.OnCameraIdleListener() { // from class: wp3.n0
            @Override // com.google.android.gms.maps.GoogleMap.OnCameraIdleListener
            public final void onCameraIdle() {
                C80206r0.m253441j(this.f331415d);
            }
        });
        this.map.setOnCameraMoveCanceledListener(new GoogleMap.OnCameraMoveCanceledListener() { // from class: wp3.o0
            @Override // com.google.android.gms.maps.GoogleMap.OnCameraMoveCanceledListener
            public final void onCameraMoveCanceled() {
                C80206r0.m253442k(this.f331419d);
            }
        });
        this.map.setOnCameraMoveStartedListener(new GoogleMap.OnCameraMoveStartedListener() { // from class: wp3.p0
            @Override // com.google.android.gms.maps.GoogleMap.OnCameraMoveStartedListener
            public final void onCameraMoveStarted(int i14) {
                C80206r0.m253443l(this.f331421d, i14);
            }
        });
        this.map.setOnCameraMoveListener(new GoogleMap.OnCameraMoveListener() { // from class: wp3.q0
            @Override // com.google.android.gms.maps.GoogleMap.OnCameraMoveListener
            public final void onCameraMove() {
                C80206r0.m253444m(this.f331434d);
            }
        });
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final InterfaceC42755d getDensity() {
        return this.density;
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final EnumC42771t getLayoutDirection() {
        return this.layoutDirection;
    }

    /* renamed from: n */
    public final void m253447n(@NotNull C80151b value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.m123810e(value, this.cameraPositionState)) {
            return;
        }
        this.cameraPositionState.m253283w(null);
        this.cameraPositionState = value;
        value.m253283w(this.map);
    }

    /* renamed from: o */
    public final void m253448o(String str) {
        this.contentDescription = str;
        this.map.setContentDescription(str);
    }

    /* renamed from: p */
    public final void m253449p(@NotNull InterfaceC42755d interfaceC42755d) {
        Intrinsics.checkNotNullParameter(interfaceC42755d, "<set-?>");
        this.density = interfaceC42755d;
    }

    /* renamed from: q */
    public final void m253450q(@NotNull EnumC42771t enumC42771t) {
        Intrinsics.checkNotNullParameter(enumC42771t, "<set-?>");
        this.layoutDirection = enumC42771t;
    }
}

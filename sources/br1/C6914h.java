package br1;

import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.BoundsKt;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRepository;
import cr1.InterfaceC20538d;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: MapCardState.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0001\u0018\u0000 '2\u00020\u0001:\u0001\u0017B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR+\u0010$\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d8@@AX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!\"\u0004\b\"\u0010#R+\u0010)\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020%8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010 \u001a\u0004\b\u001a\u0010&\"\u0004\b'\u0010(¨\u0006*"}, m122960d2 = {"Lbr1/h;", "", "Lkotlin/Lazy;", "Lcom/eg/shareduicomponents/common/typeahead/googleplacesservice/GooglePlacesRepository;", "googlePlacesRepository", "Lkotlin/coroutines/CoroutineContext;", "dispatcher", "<init>", "(Lkotlin/Lazy;Lkotlin/coroutines/CoroutineContext;)V", "", "id", "Lcom/expedia/android/maps/api/EGLatLng;", "location", "", "h", "(Ljava/lang/String;Lcom/expedia/android/maps/api/EGLatLng;)V", "g", PhoneLaunchActivity.TAG, "()V", "Lcom/expedia/android/maps/api/Bounds;", "newBounds", "d", "(Lcom/expedia/android/maps/api/Bounds;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/Lazy;", "Lxv3/o0;", "b", "Lxv3/o0;", "scope", "Lcr1/d;", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ln0/i1;", "()Lcr1/d;", "i", "(Lcr1/d;)V", "visibleMapCard", "", "()Z", "e", "(Z)V", "allowMapCardDispose", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: br1.h */
/* loaded from: classes18.dex */
public final class C6914h {

    /* renamed from: f */
    public static final int f36179f = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy<GooglePlacesRepository> googlePlacesRepository;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 scope;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 visibleMapCard;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 allowMapCardDispose;

    /* compiled from: MapCardState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.map.mapcard.presentation.MapCardState$setPlaceOfInterestCardByPlaceId$1", m123675f = "MapCardState.kt", m123676l = {49, 50}, m123677m = "invokeSuspend")
    /* renamed from: br1.h$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f36184d;

        /* renamed from: e */
        public Object f36185e;

        /* renamed from: f */
        public Object f36186f;

        /* renamed from: g */
        public Object f36187g;

        /* renamed from: h */
        public Object f36188h;

        /* renamed from: i */
        public int f36189i;

        /* renamed from: k */
        public final /* synthetic */ String f36191k;

        /* renamed from: l */
        public final /* synthetic */ EGLatLng f36192l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, EGLatLng eGLatLng, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f36191k = str;
            this.f36192l = eGLatLng;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C6914h.this.new b(this.f36191k, this.f36192l, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x00ae  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x00b9  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instructions count: 228
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: br1.C6914h.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C6914h(@NotNull Lazy<GooglePlacesRepository> googlePlacesRepository, @NotNull CoroutineContext dispatcher) {
        Intrinsics.checkNotNullParameter(googlePlacesRepository, "googlePlacesRepository");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.googlePlacesRepository = googlePlacesRepository;
        this.scope = C84107p0.m264714a(dispatcher);
        this.visibleMapCard = C53513x2.m167685f(InterfaceC20538d.a.f70601a, null, 2, null);
        this.allowMapCardDispose = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final boolean m29692b() {
        return ((Boolean) this.allowMapCardDispose.getValue()).booleanValue();
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC20538d m29693c() {
        return (InterfaceC20538d) this.visibleMapCard.getValue();
    }

    /* renamed from: d */
    public final void m29694d(@NotNull Bounds newBounds) {
        Intrinsics.checkNotNullParameter(newBounds, "newBounds");
        InterfaceC20538d interfaceC20538dM29693c = m29693c();
        EGLatLng location = interfaceC20538dM29693c instanceof InterfaceC20538d.PlaceOfInterestMapCard ? ((InterfaceC20538d.PlaceOfInterestMapCard) interfaceC20538dM29693c).getLocation() : interfaceC20538dM29693c instanceof InterfaceC20538d.PlaceMapCard ? ((InterfaceC20538d.PlaceMapCard) interfaceC20538dM29693c).getLocation() : null;
        if (location == null || BoundsKt.contains(newBounds, location)) {
            return;
        }
        m29696f();
    }

    /* renamed from: e */
    public final void m29695e(boolean z14) {
        this.allowMapCardDispose.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: f */
    public final void m29696f() {
        m29695e(true);
        m29699i(InterfaceC20538d.a.f70601a);
    }

    /* renamed from: g */
    public final void m29697g(@NotNull String id4, @NotNull EGLatLng location) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(location, "location");
        m29695e(false);
        m29699i(new InterfaceC20538d.PlaceMapCard(id4, location));
    }

    /* renamed from: h */
    public final void m29698h(@NotNull String id4, @NotNull EGLatLng location) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(location, "location");
        m29695e(false);
        m29699i(new InterfaceC20538d.PlaceOfInterestMapCard(null, true, location, 1, null));
        C84086k.m264625d(this.scope, null, null, new b(id4, location, null), 3, null);
    }

    /* renamed from: i */
    public final void m29699i(@NotNull InterfaceC20538d interfaceC20538d) {
        Intrinsics.checkNotNullParameter(interfaceC20538d, "<set-?>");
        this.visibleMapCard.setValue(interfaceC20538d);
    }

    public /* synthetic */ C6914h(Lazy lazy, CoroutineContext coroutineContext, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(lazy, (i14 & 2) != 0 ? C84060e1.m264495b() : coroutineContext);
    }
}

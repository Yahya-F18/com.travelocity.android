package com.expedia.android.egdirections.google;

import com.expedia.android.maps.BuildConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import rw3.C66206d2;
import rw3.C66213f;
import rw3.C66281s2;

/* compiled from: GoogleMapsDirectionsAPIResponse.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0001\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B+\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0002\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/android/egdirections/google/GoogleMapsDirectionsAPIResponse;", "", "<init>", "()V", "", "seen0", "", "Lcom/expedia/android/egdirections/google/Routes;", "routes", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/util/List;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$com_expedia_android_maps", "(Lcom/expedia/android/egdirections/google/GoogleMapsDirectionsAPIResponse;Lqw3/d;Lpw3/f;)V", "write$Self", "Ljava/util/List;", "getRoutes", "()Ljava/util/List;", "setRoutes", "(Ljava/util/List;)V", "Companion", "$serializer", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes3.dex */
public final class GoogleMapsDirectionsAPIResponse {
    public List<Routes> routes;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {new C66213f(Routes$$serializer.INSTANCE)};

    /* compiled from: GoogleMapsDirectionsAPIResponse.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/egdirections/google/GoogleMapsDirectionsAPIResponse$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/android/egdirections/google/GoogleMapsDirectionsAPIResponse;", "serializer", "()Lnw3/d;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<GoogleMapsDirectionsAPIResponse> serializer() {
            return GoogleMapsDirectionsAPIResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public GoogleMapsDirectionsAPIResponse() {
    }

    @NotNull
    public final List<Routes> getRoutes() {
        List<Routes> list = this.routes;
        if (list != null) {
            return list;
        }
        Intrinsics.m123828w("routes");
        return null;
    }

    public final void setRoutes(@NotNull List<Routes> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.routes = list;
    }

    public /* synthetic */ GoogleMapsDirectionsAPIResponse(int i14, List list, C66281s2 c66281s2) {
        if (1 != (i14 & 1)) {
            C66206d2.m207664a(i14, 1, GoogleMapsDirectionsAPIResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.routes = list;
    }
}

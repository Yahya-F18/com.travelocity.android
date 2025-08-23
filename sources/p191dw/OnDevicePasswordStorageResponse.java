package p191dw;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: OnDevicePasswordStorageResponse.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Ldw/i8;", "Lma/m0;", "", "__typename", "Ldw/k8;", "onDevicePasswordStorageSuccessResponse", "Ldw/f8;", "onDevicePasswordStorageFallbackResponse", "Ldw/a8;", "onDevicePasswordStorageFailureResponse", "<init>", "(Ljava/lang/String;Ldw/k8;Ldw/f8;Ldw/a8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Ldw/k8;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ldw/k8;", PhoneLaunchActivity.TAG, "Ldw/f8;", "b", "()Ldw/f8;", "g", "Ldw/a8;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ldw/a8;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dw.i8, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class OnDevicePasswordStorageResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final OnDevicePasswordStorageSuccessResponse onDevicePasswordStorageSuccessResponse;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final OnDevicePasswordStorageFallbackResponse onDevicePasswordStorageFallbackResponse;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final OnDevicePasswordStorageFailureResponse onDevicePasswordStorageFailureResponse;

    public OnDevicePasswordStorageResponse(@NotNull String __typename, OnDevicePasswordStorageSuccessResponse onDevicePasswordStorageSuccessResponse, OnDevicePasswordStorageFallbackResponse onDevicePasswordStorageFallbackResponse, OnDevicePasswordStorageFailureResponse onDevicePasswordStorageFailureResponse) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.onDevicePasswordStorageSuccessResponse = onDevicePasswordStorageSuccessResponse;
        this.onDevicePasswordStorageFallbackResponse = onDevicePasswordStorageFallbackResponse;
        this.onDevicePasswordStorageFailureResponse = onDevicePasswordStorageFailureResponse;
    }

    /* renamed from: a, reason: from getter */
    public final OnDevicePasswordStorageFailureResponse getOnDevicePasswordStorageFailureResponse() {
        return this.onDevicePasswordStorageFailureResponse;
    }

    /* renamed from: b, reason: from getter */
    public final OnDevicePasswordStorageFallbackResponse getOnDevicePasswordStorageFallbackResponse() {
        return this.onDevicePasswordStorageFallbackResponse;
    }

    /* renamed from: c, reason: from getter */
    public final OnDevicePasswordStorageSuccessResponse getOnDevicePasswordStorageSuccessResponse() {
        return this.onDevicePasswordStorageSuccessResponse;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnDevicePasswordStorageResponse)) {
            return false;
        }
        OnDevicePasswordStorageResponse onDevicePasswordStorageResponse = (OnDevicePasswordStorageResponse) other;
        return Intrinsics.m123810e(this.__typename, onDevicePasswordStorageResponse.__typename) && Intrinsics.m123810e(this.onDevicePasswordStorageSuccessResponse, onDevicePasswordStorageResponse.onDevicePasswordStorageSuccessResponse) && Intrinsics.m123810e(this.onDevicePasswordStorageFallbackResponse, onDevicePasswordStorageResponse.onDevicePasswordStorageFallbackResponse) && Intrinsics.m123810e(this.onDevicePasswordStorageFailureResponse, onDevicePasswordStorageResponse.onDevicePasswordStorageFailureResponse);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        OnDevicePasswordStorageSuccessResponse onDevicePasswordStorageSuccessResponse = this.onDevicePasswordStorageSuccessResponse;
        int iHashCode2 = (iHashCode + (onDevicePasswordStorageSuccessResponse == null ? 0 : onDevicePasswordStorageSuccessResponse.hashCode())) * 31;
        OnDevicePasswordStorageFallbackResponse onDevicePasswordStorageFallbackResponse = this.onDevicePasswordStorageFallbackResponse;
        int iHashCode3 = (iHashCode2 + (onDevicePasswordStorageFallbackResponse == null ? 0 : onDevicePasswordStorageFallbackResponse.hashCode())) * 31;
        OnDevicePasswordStorageFailureResponse onDevicePasswordStorageFailureResponse = this.onDevicePasswordStorageFailureResponse;
        return iHashCode3 + (onDevicePasswordStorageFailureResponse != null ? onDevicePasswordStorageFailureResponse.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OnDevicePasswordStorageResponse(__typename=" + this.__typename + ", onDevicePasswordStorageSuccessResponse=" + this.onDevicePasswordStorageSuccessResponse + ", onDevicePasswordStorageFallbackResponse=" + this.onDevicePasswordStorageFallbackResponse + ", onDevicePasswordStorageFailureResponse=" + this.onDevicePasswordStorageFailureResponse + ")";
    }
}

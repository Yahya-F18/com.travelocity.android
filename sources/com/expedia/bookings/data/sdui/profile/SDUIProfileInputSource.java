package com.expedia.bookings.data.sdui.profile;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIProfileComponent.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/profile/SDUIProfileInputSource;", "", "deeplink", "", "requestedInputs", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getDeeplink", "()Ljava/lang/String;", "getRequestedInputs", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUIProfileInputSource {

    @NotNull
    private final String deeplink;

    @NotNull
    private final List<String> requestedInputs;

    public SDUIProfileInputSource(@NotNull String deeplink, @NotNull List<String> requestedInputs) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        Intrinsics.checkNotNullParameter(requestedInputs, "requestedInputs");
        this.deeplink = deeplink;
        this.requestedInputs = requestedInputs;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SDUIProfileInputSource copy$default(SDUIProfileInputSource sDUIProfileInputSource, String str, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUIProfileInputSource.deeplink;
        }
        if ((i14 & 2) != 0) {
            list = sDUIProfileInputSource.requestedInputs;
        }
        return sDUIProfileInputSource.copy(str, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    @NotNull
    public final List<String> component2() {
        return this.requestedInputs;
    }

    @NotNull
    public final SDUIProfileInputSource copy(@NotNull String deeplink, @NotNull List<String> requestedInputs) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        Intrinsics.checkNotNullParameter(requestedInputs, "requestedInputs");
        return new SDUIProfileInputSource(deeplink, requestedInputs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIProfileInputSource)) {
            return false;
        }
        SDUIProfileInputSource sDUIProfileInputSource = (SDUIProfileInputSource) other;
        return Intrinsics.m123810e(this.deeplink, sDUIProfileInputSource.deeplink) && Intrinsics.m123810e(this.requestedInputs, sDUIProfileInputSource.requestedInputs);
    }

    @NotNull
    public final String getDeeplink() {
        return this.deeplink;
    }

    @NotNull
    public final List<String> getRequestedInputs() {
        return this.requestedInputs;
    }

    public int hashCode() {
        return (this.deeplink.hashCode() * 31) + this.requestedInputs.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUIProfileInputSource(deeplink=" + this.deeplink + ", requestedInputs=" + this.requestedInputs + ")";
    }
}

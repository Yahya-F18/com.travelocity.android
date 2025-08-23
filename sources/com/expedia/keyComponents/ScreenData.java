package com.expedia.keyComponents;

import com.expedia.bookings.androidcommon.performance.ScreenIdentifier;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ScreenData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/keyComponents/ScreenData;", "", "screenId", "Lcom/expedia/bookings/androidcommon/performance/ScreenIdentifier;", "keyComponentIds", "", "", "<init>", "(Lcom/expedia/bookings/androidcommon/performance/ScreenIdentifier;Ljava/util/List;)V", "getScreenId", "()Lcom/expedia/bookings/androidcommon/performance/ScreenIdentifier;", "getKeyComponentIds", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ScreenData {
    public static final int $stable = 8;

    @NotNull
    private final List<String> keyComponentIds;

    @NotNull
    private final ScreenIdentifier screenId;

    public ScreenData(@NotNull ScreenIdentifier screenId, @NotNull List<String> keyComponentIds) {
        Intrinsics.checkNotNullParameter(screenId, "screenId");
        Intrinsics.checkNotNullParameter(keyComponentIds, "keyComponentIds");
        this.screenId = screenId;
        this.keyComponentIds = keyComponentIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ScreenData copy$default(ScreenData screenData, ScreenIdentifier screenIdentifier, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            screenIdentifier = screenData.screenId;
        }
        if ((i14 & 2) != 0) {
            list = screenData.keyComponentIds;
        }
        return screenData.copy(screenIdentifier, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ScreenIdentifier getScreenId() {
        return this.screenId;
    }

    @NotNull
    public final List<String> component2() {
        return this.keyComponentIds;
    }

    @NotNull
    public final ScreenData copy(@NotNull ScreenIdentifier screenId, @NotNull List<String> keyComponentIds) {
        Intrinsics.checkNotNullParameter(screenId, "screenId");
        Intrinsics.checkNotNullParameter(keyComponentIds, "keyComponentIds");
        return new ScreenData(screenId, keyComponentIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScreenData)) {
            return false;
        }
        ScreenData screenData = (ScreenData) other;
        return Intrinsics.m123810e(this.screenId, screenData.screenId) && Intrinsics.m123810e(this.keyComponentIds, screenData.keyComponentIds);
    }

    @NotNull
    public final List<String> getKeyComponentIds() {
        return this.keyComponentIds;
    }

    @NotNull
    public final ScreenIdentifier getScreenId() {
        return this.screenId;
    }

    public int hashCode() {
        return (this.screenId.hashCode() * 31) + this.keyComponentIds.hashCode();
    }

    @NotNull
    public String toString() {
        return "ScreenData(screenId=" + this.screenId + ", keyComponentIds=" + this.keyComponentIds + ")";
    }
}

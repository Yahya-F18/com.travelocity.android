package com.expedia.bookings.androidcommon.action;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyMarqueeImpressionAction.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/LazyMarqueeImpressionAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateFromStorefrontAction;", "mesoAdUrls", "", "", "<init>", "(Ljava/util/List;)V", "getMesoAdUrls", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class LazyMarqueeImpressionAction implements NavigateFromStorefrontAction {
    public static final int $stable = 8;

    @NotNull
    private final List<String> mesoAdUrls;

    public LazyMarqueeImpressionAction(@NotNull List<String> mesoAdUrls) {
        Intrinsics.checkNotNullParameter(mesoAdUrls, "mesoAdUrls");
        this.mesoAdUrls = mesoAdUrls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LazyMarqueeImpressionAction copy$default(LazyMarqueeImpressionAction lazyMarqueeImpressionAction, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = lazyMarqueeImpressionAction.mesoAdUrls;
        }
        return lazyMarqueeImpressionAction.copy(list);
    }

    @NotNull
    public final List<String> component1() {
        return this.mesoAdUrls;
    }

    @NotNull
    public final LazyMarqueeImpressionAction copy(@NotNull List<String> mesoAdUrls) {
        Intrinsics.checkNotNullParameter(mesoAdUrls, "mesoAdUrls");
        return new LazyMarqueeImpressionAction(mesoAdUrls);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LazyMarqueeImpressionAction) && Intrinsics.m123810e(this.mesoAdUrls, ((LazyMarqueeImpressionAction) other).mesoAdUrls);
    }

    @NotNull
    public final List<String> getMesoAdUrls() {
        return this.mesoAdUrls;
    }

    public int hashCode() {
        return this.mesoAdUrls.hashCode();
    }

    @NotNull
    public String toString() {
        return "LazyMarqueeImpressionAction(mesoAdUrls=" + this.mesoAdUrls + ")";
    }
}

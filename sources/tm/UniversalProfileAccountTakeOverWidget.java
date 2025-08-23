package tm;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileAccountTakeOverWidget.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ltm/o0;", "Lma/m0;", "", "__typename", "Ltm/o0$a;", "onUniversalProfileAccountTakeOverCsrfWidget", "<init>", "(Ljava/lang/String;Ltm/o0$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", "Ltm/o0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ltm/o0$a;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.o0, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class UniversalProfileAccountTakeOverWidget implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final OnUniversalProfileAccountTakeOverCsrfWidget onUniversalProfileAccountTakeOverCsrfWidget;

    /* compiled from: UniversalProfileAccountTakeOverWidget.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Ltm/o0$a;", "", "", "content", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.o0$a, reason: from toString */
    public static final /* data */ class OnUniversalProfileAccountTakeOverCsrfWidget {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String content;

        public OnUniversalProfileAccountTakeOverCsrfWidget(@NotNull String content) {
            Intrinsics.checkNotNullParameter(content, "content");
            this.content = content;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnUniversalProfileAccountTakeOverCsrfWidget) && Intrinsics.m123810e(this.content, ((OnUniversalProfileAccountTakeOverCsrfWidget) other).content);
        }

        public int hashCode() {
            return this.content.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnUniversalProfileAccountTakeOverCsrfWidget(content=" + this.content + ")";
        }
    }

    public UniversalProfileAccountTakeOverWidget(@NotNull String __typename, OnUniversalProfileAccountTakeOverCsrfWidget onUniversalProfileAccountTakeOverCsrfWidget) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.onUniversalProfileAccountTakeOverCsrfWidget = onUniversalProfileAccountTakeOverCsrfWidget;
    }

    /* renamed from: a, reason: from getter */
    public final OnUniversalProfileAccountTakeOverCsrfWidget getOnUniversalProfileAccountTakeOverCsrfWidget() {
        return this.onUniversalProfileAccountTakeOverCsrfWidget;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileAccountTakeOverWidget)) {
            return false;
        }
        UniversalProfileAccountTakeOverWidget universalProfileAccountTakeOverWidget = (UniversalProfileAccountTakeOverWidget) other;
        return Intrinsics.m123810e(this.__typename, universalProfileAccountTakeOverWidget.__typename) && Intrinsics.m123810e(this.onUniversalProfileAccountTakeOverCsrfWidget, universalProfileAccountTakeOverWidget.onUniversalProfileAccountTakeOverCsrfWidget);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        OnUniversalProfileAccountTakeOverCsrfWidget onUniversalProfileAccountTakeOverCsrfWidget = this.onUniversalProfileAccountTakeOverCsrfWidget;
        return iHashCode + (onUniversalProfileAccountTakeOverCsrfWidget == null ? 0 : onUniversalProfileAccountTakeOverCsrfWidget.hashCode());
    }

    @NotNull
    public String toString() {
        return "UniversalProfileAccountTakeOverWidget(__typename=" + this.__typename + ", onUniversalProfileAccountTakeOverCsrfWidget=" + this.onUniversalProfileAccountTakeOverCsrfWidget + ")";
    }
}

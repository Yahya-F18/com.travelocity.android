package nl2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p587rx.APIPriceInsightsTrackingToggle;

/* compiled from: ToggleAction.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\f\nB#\b\u0004\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\n\u0010\u0012\u0082\u0001\u0002\u0013\u0014¨\u0006\u0015"}, m122960d2 = {"Lnl2/d;", "T", "", "item", "Lnl2/a;", "type", "Lke/l;", "analytics", "<init>", "(Ljava/lang/Object;Lnl2/a;Lke/l;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "Lnl2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lnl2/a;", "Lke/l;", "()Lke/l;", "Lnl2/d$a;", "Lnl2/d$b;", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nl2.d */
/* loaded from: classes2.dex */
public abstract class AbstractC55411d<T> {

    /* renamed from: a, reason: from kotlin metadata */
    public final T item;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EnumC55408a type;

    /* renamed from: c, reason: from kotlin metadata */
    public final ClientSideAnalytics analytics;

    /* compiled from: ToggleAction.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lnl2/d$a;", "Lnl2/d;", "Lrx/r5$b;", "data", "Lke/l;", "clientAnalytics", "<init>", "(Lrx/r5$b;Lke/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lrx/r5$b;", "getData", "()Lrx/r5$b;", "e", "Lke/l;", "getClientAnalytics", "()Lke/l;", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nl2.d$a, reason: from toString */
    public static final /* data */ class ToggleOffAction extends AbstractC55411d<APIPriceInsightsTrackingToggle.ToggleOffAction> {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIPriceInsightsTrackingToggle.ToggleOffAction data;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final ClientSideAnalytics clientAnalytics;

        public /* synthetic */ ToggleOffAction(APIPriceInsightsTrackingToggle.ToggleOffAction toggleOffAction, ClientSideAnalytics clientSideAnalytics, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(toggleOffAction, (i14 & 2) != 0 ? null : clientSideAnalytics);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToggleOffAction)) {
                return false;
            }
            ToggleOffAction toggleOffAction = (ToggleOffAction) other;
            return Intrinsics.m123810e(this.data, toggleOffAction.data) && Intrinsics.m123810e(this.clientAnalytics, toggleOffAction.clientAnalytics);
        }

        public int hashCode() {
            int iHashCode = this.data.hashCode() * 31;
            ClientSideAnalytics clientSideAnalytics = this.clientAnalytics;
            return iHashCode + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode());
        }

        @NotNull
        public String toString() {
            return "ToggleOffAction(data=" + this.data + ", clientAnalytics=" + this.clientAnalytics + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ToggleOffAction(@NotNull APIPriceInsightsTrackingToggle.ToggleOffAction data, ClientSideAnalytics clientSideAnalytics) {
            super(data, EnumC55408a.f219434e, clientSideAnalytics, null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
            this.clientAnalytics = clientSideAnalytics;
        }
    }

    /* compiled from: ToggleAction.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lnl2/d$b;", "Lnl2/d;", "Lrx/r5$c;", "data", "Lke/l;", "clientAnalytics", "<init>", "(Lrx/r5$c;Lke/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lrx/r5$c;", "getData", "()Lrx/r5$c;", "e", "Lke/l;", "getClientAnalytics", "()Lke/l;", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nl2.d$b, reason: from toString */
    public static final /* data */ class ToggleOnAction extends AbstractC55411d<APIPriceInsightsTrackingToggle.ToggleOnAction> {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIPriceInsightsTrackingToggle.ToggleOnAction data;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final ClientSideAnalytics clientAnalytics;

        public /* synthetic */ ToggleOnAction(APIPriceInsightsTrackingToggle.ToggleOnAction toggleOnAction, ClientSideAnalytics clientSideAnalytics, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(toggleOnAction, (i14 & 2) != 0 ? null : clientSideAnalytics);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToggleOnAction)) {
                return false;
            }
            ToggleOnAction toggleOnAction = (ToggleOnAction) other;
            return Intrinsics.m123810e(this.data, toggleOnAction.data) && Intrinsics.m123810e(this.clientAnalytics, toggleOnAction.clientAnalytics);
        }

        public int hashCode() {
            int iHashCode = this.data.hashCode() * 31;
            ClientSideAnalytics clientSideAnalytics = this.clientAnalytics;
            return iHashCode + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode());
        }

        @NotNull
        public String toString() {
            return "ToggleOnAction(data=" + this.data + ", clientAnalytics=" + this.clientAnalytics + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ToggleOnAction(@NotNull APIPriceInsightsTrackingToggle.ToggleOnAction data, ClientSideAnalytics clientSideAnalytics) {
            super(data, EnumC55408a.f219433d, clientSideAnalytics, null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
            this.clientAnalytics = clientSideAnalytics;
        }
    }

    public /* synthetic */ AbstractC55411d(Object obj, EnumC55408a enumC55408a, ClientSideAnalytics clientSideAnalytics, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, enumC55408a, clientSideAnalytics);
    }

    /* renamed from: a, reason: from getter */
    public ClientSideAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: b */
    public final T m172587b() {
        return this.item;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC55408a getType() {
        return this.type;
    }

    public AbstractC55411d(T t14, EnumC55408a enumC55408a, ClientSideAnalytics clientSideAnalytics) {
        this.item = t14;
        this.type = enumC55408a;
        this.analytics = clientSideAnalytics;
    }
}

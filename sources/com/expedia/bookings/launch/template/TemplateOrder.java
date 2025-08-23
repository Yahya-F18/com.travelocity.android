package com.expedia.bookings.launch.template;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TemplateOrder.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fJ \u0010\u0010\u001a\u0004\u0018\u00010\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\f\u001a\u00020\rH\u0002J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\u0012\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\rHÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/launch/template/TemplateOrder;", "", "order", "", "Lcom/expedia/bookings/launch/template/TemplateID;", "<init>", "(Ljava/util/List;)V", "getOrder", "()Ljava/util/List;", "defaultOrder", "Lcom/expedia/bookings/launch/template/TemplateOrder$Companion$DefaultOrder;", "getSlot", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "isWarmStart", "", "safeGet", "component1", "copy", "equals", "other", "hashCode", "toString", "", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TemplateOrder {

    @NotNull
    private final Companion.DefaultOrder defaultOrder = INSTANCE.getDefaultOrder();
    private final List<TemplateID> order;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: TemplateOrder.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/launch/template/TemplateOrder$Companion;", "", "<init>", "()V", "getDefaultOrder", "Lcom/expedia/bookings/launch/template/TemplateOrder$Companion$DefaultOrder;", "default", "Lcom/expedia/bookings/launch/template/TemplateOrder;", "DefaultOrder", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {

        /* compiled from: TemplateOrder.kt */
        @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/launch/template/TemplateOrder$Companion$DefaultOrder;", "", "warmOrder", "", "Lcom/expedia/bookings/launch/template/TemplateID;", "coldOrder", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getWarmOrder", "()Ljava/util/List;", "getColdOrder", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final /* data */ class DefaultOrder {
            public static final int $stable = 8;

            @NotNull
            private final List<TemplateID> coldOrder;

            @NotNull
            private final List<TemplateID> warmOrder;

            /* JADX WARN: Multi-variable type inference failed */
            public DefaultOrder(@NotNull List<? extends TemplateID> warmOrder, @NotNull List<? extends TemplateID> coldOrder) {
                Intrinsics.checkNotNullParameter(warmOrder, "warmOrder");
                Intrinsics.checkNotNullParameter(coldOrder, "coldOrder");
                this.warmOrder = warmOrder;
                this.coldOrder = coldOrder;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ DefaultOrder copy$default(DefaultOrder defaultOrder, List list, List list2, int i14, Object obj) {
                if ((i14 & 1) != 0) {
                    list = defaultOrder.warmOrder;
                }
                if ((i14 & 2) != 0) {
                    list2 = defaultOrder.coldOrder;
                }
                return defaultOrder.copy(list, list2);
            }

            @NotNull
            public final List<TemplateID> component1() {
                return this.warmOrder;
            }

            @NotNull
            public final List<TemplateID> component2() {
                return this.coldOrder;
            }

            @NotNull
            public final DefaultOrder copy(@NotNull List<? extends TemplateID> warmOrder, @NotNull List<? extends TemplateID> coldOrder) {
                Intrinsics.checkNotNullParameter(warmOrder, "warmOrder");
                Intrinsics.checkNotNullParameter(coldOrder, "coldOrder");
                return new DefaultOrder(warmOrder, coldOrder);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DefaultOrder)) {
                    return false;
                }
                DefaultOrder defaultOrder = (DefaultOrder) other;
                return Intrinsics.m123810e(this.warmOrder, defaultOrder.warmOrder) && Intrinsics.m123810e(this.coldOrder, defaultOrder.coldOrder);
            }

            @NotNull
            public final List<TemplateID> getColdOrder() {
                return this.coldOrder;
            }

            @NotNull
            public final List<TemplateID> getWarmOrder() {
                return this.warmOrder;
            }

            public int hashCode() {
                return (this.warmOrder.hashCode() * 31) + this.coldOrder.hashCode();
            }

            @NotNull
            public String toString() {
                return "DefaultOrder(warmOrder=" + this.warmOrder + ", coldOrder=" + this.coldOrder + ")";
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: default, reason: not valid java name */
        public final TemplateOrder m279879default() {
            return new TemplateOrder(null);
        }

        @NotNull
        public final DefaultOrder getDefaultOrder() {
            TemplateID templateID = TemplateID.BOOKED_SAVED_TRIPS;
            TemplateID templateID2 = TemplateID.RECENT_SEARCHES;
            TemplateID templateID3 = TemplateID.ALTERNATE_PROPERTY_RECOMMENDATIONS;
            TemplateID templateID4 = TemplateID.RECENTLY_VIEWED_PROPERTIES;
            TemplateID templateID5 = TemplateID.DESTINATION_RECOMMENDATIONS;
            TemplateID templateID6 = TemplateID.DEALS_COLLECTIONS;
            TemplateID templateID7 = TemplateID.PROPERTY_THEMES;
            return new DefaultOrder(C41063f.m123530q(templateID, templateID2, templateID3, templateID4, templateID5, templateID6, templateID7), C41063f.m123530q(templateID, templateID2, templateID3, templateID4, templateID7, templateID6, templateID5));
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TemplateOrder(List<? extends TemplateID> list) {
        this.order = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TemplateOrder copy$default(TemplateOrder templateOrder, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = templateOrder.order;
        }
        return templateOrder.copy(list);
    }

    public static /* synthetic */ TemplateID getSlot$default(TemplateOrder templateOrder, int i14, boolean z14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            z14 = false;
        }
        return templateOrder.getSlot(i14, z14);
    }

    private final TemplateID safeGet(List<? extends TemplateID> order, int index) {
        if (index < order.size()) {
            return order.get(index);
        }
        return null;
    }

    public final List<TemplateID> component1() {
        return this.order;
    }

    @NotNull
    public final TemplateOrder copy(List<? extends TemplateID> order) {
        return new TemplateOrder(order);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TemplateOrder) && Intrinsics.m123810e(this.order, ((TemplateOrder) other).order);
    }

    public final List<TemplateID> getOrder() {
        return this.order;
    }

    public final TemplateID getSlot(int index, boolean isWarmStart) {
        List<TemplateID> list = this.order;
        return list != null ? safeGet(list, index) : isWarmStart ? safeGet(this.defaultOrder.getWarmOrder(), index) : safeGet(this.defaultOrder.getColdOrder(), index);
    }

    public int hashCode() {
        List<TemplateID> list = this.order;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "TemplateOrder(order=" + this.order + ")";
    }
}

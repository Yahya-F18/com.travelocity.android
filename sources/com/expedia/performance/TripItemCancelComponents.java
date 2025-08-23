package com.expedia.performance;

import com.expedia.bookings.androidcommon.performance.ComponentId;
import com.expedia.performance.tracker.model.KeyComponent;
import com.expedia.performance.tracker.model.ScreenId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.C41080w;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripItemCancelComponents.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/performance/TripItemCancelComponents;", "", "<init>", "()V", "components", "", "Lcom/expedia/performance/tracker/model/KeyComponent;", "getComponents", "()Ljava/util/Set;", "ids", "", "", "getIds", "()Ljava/util/List;", "TripItemCancelComponentId", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripItemCancelComponents {
    public static final int $stable = 8;

    @NotNull
    private final Set<KeyComponent> components = C41080w.m123628d(new KeyComponent(ScreenId.TRIP_ITEM_CANCEL, TripItemCancelComponentId.TRIP_ITEM_CANCEL, C41062e.m123518e("tripCancel"), null, 8, null));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: TripItemCancelComponents.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0003\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/performance/TripItemCancelComponents$TripItemCancelComponentId;", "Lcom/expedia/bookings/androidcommon/performance/ComponentId;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "TRIP_ITEM_CANCEL", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class TripItemCancelComponentId implements ComponentId {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TripItemCancelComponentId[] $VALUES;
        public static final TripItemCancelComponentId TRIP_ITEM_CANCEL = new TripItemCancelComponentId("TRIP_ITEM_CANCEL", 0, "trip_item_cancel");

        @NotNull
        private final String id;

        private static final /* synthetic */ TripItemCancelComponentId[] $values() {
            return new TripItemCancelComponentId[]{TRIP_ITEM_CANCEL};
        }

        static {
            TripItemCancelComponentId[] tripItemCancelComponentIdArr$values = $values();
            $VALUES = tripItemCancelComponentIdArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(tripItemCancelComponentIdArr$values);
        }

        private TripItemCancelComponentId(String str, int i14, String str2) {
            this.id = str2;
        }

        @NotNull
        public static EnumEntries<TripItemCancelComponentId> getEntries() {
            return $ENTRIES;
        }

        public static TripItemCancelComponentId valueOf(String str) {
            return (TripItemCancelComponentId) Enum.valueOf(TripItemCancelComponentId.class, str);
        }

        public static TripItemCancelComponentId[] values() {
            return (TripItemCancelComponentId[]) $VALUES.clone();
        }

        @Override // com.expedia.bookings.androidcommon.performance.ComponentId
        @NotNull
        /* renamed from: id, reason: from getter */
        public String getId() {
            return this.id;
        }
    }

    @NotNull
    public final Set<KeyComponent> getComponents() {
        return this.components;
    }

    @NotNull
    public final List<String> getIds() {
        Set<KeyComponent> set = this.components;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((KeyComponent) it.next()).getComponentId().getId());
        }
        return arrayList;
    }
}

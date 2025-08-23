package com.expedia.productsearchforms.keyComponents;

import com.expedia.bookings.androidcommon.data.lodging.PdpNTTIComponentListTypes;
import com.expedia.bookings.androidcommon.performance.ComponentId;
import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarsSearchFormsKeyComponents.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000eB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0016J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/productsearchforms/keyComponents/CarsSearchFormsKeyComponents;", "Lcom/expedia/productsearchforms/keyComponents/SearchFormLoBKeyComponents;", "<init>", "()V", "getScreenId", "Lcom/expedia/performance/tracker/model/ScreenId;", "getComponentsIds", "", "", "nttiComponentListTypes", "Lcom/expedia/bookings/androidcommon/data/lodging/PdpNTTIComponentListTypes;", "getComponents", "", "Lcom/expedia/bookings/androidcommon/performance/ScreenKeyComponent;", "ShoppingComponentId", "product-search-forms_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class CarsSearchFormsKeyComponents implements SearchFormLoBKeyComponents {
    public static final int $stable = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: CarsSearchFormsKeyComponents.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0003\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/productsearchforms/keyComponents/CarsSearchFormsKeyComponents$ShoppingComponentId;", "Lcom/expedia/bookings/androidcommon/performance/ComponentId;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "PROPERTY_SEARCH_FORM", "product-search-forms_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ShoppingComponentId implements ComponentId {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ShoppingComponentId[] $VALUES;
        public static final ShoppingComponentId PROPERTY_SEARCH_FORM = new ShoppingComponentId("PROPERTY_SEARCH_FORM", 0, "property_search_form");

        @NotNull
        private final String id;

        private static final /* synthetic */ ShoppingComponentId[] $values() {
            return new ShoppingComponentId[]{PROPERTY_SEARCH_FORM};
        }

        static {
            ShoppingComponentId[] shoppingComponentIdArr$values = $values();
            $VALUES = shoppingComponentIdArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(shoppingComponentIdArr$values);
        }

        private ShoppingComponentId(String str, int i14, String str2) {
            this.id = str2;
        }

        @NotNull
        public static EnumEntries<ShoppingComponentId> getEntries() {
            return $ENTRIES;
        }

        public static ShoppingComponentId valueOf(String str) {
            return (ShoppingComponentId) Enum.valueOf(ShoppingComponentId.class, str);
        }

        public static ShoppingComponentId[] values() {
            return (ShoppingComponentId[]) $VALUES.clone();
        }

        @Override // com.expedia.bookings.androidcommon.performance.ComponentId
        @NotNull
        /* renamed from: id, reason: from getter */
        public String getId() {
            return this.id;
        }
    }

    @NotNull
    public final Set<ScreenKeyComponent> getComponents() {
        return C41080w.m123628d(new KeyComponent(ScreenId.UNIVERSAL_CARS_SEARCH_FORM, ShoppingComponentId.PROPERTY_SEARCH_FORM, C41062e.m123518e("CarSearchFormQuery"), null, 8, null));
    }

    @Override // com.expedia.keyComponents.LobKeyComponents
    @NotNull
    public List<String> getComponentsIds(@NotNull PdpNTTIComponentListTypes nttiComponentListTypes) {
        Intrinsics.checkNotNullParameter(nttiComponentListTypes, "nttiComponentListTypes");
        Set<ScreenKeyComponent> components = getComponents();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(components, 10));
        Iterator<T> it = components.iterator();
        while (it.hasNext()) {
            arrayList.add(((ScreenKeyComponent) it.next()).getComponentId().getId());
        }
        return arrayList;
    }

    @Override // com.expedia.keyComponents.LobKeyComponents
    @NotNull
    public ScreenId getScreenId() {
        return ScreenId.UNIVERSAL_CARS_SEARCH_FORM;
    }
}

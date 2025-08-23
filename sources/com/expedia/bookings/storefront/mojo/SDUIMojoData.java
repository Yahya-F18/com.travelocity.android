package com.expedia.bookings.storefront.mojo;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import com.expediagroup.p150ui.platform.mojo.protocol.model.StateProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIMojoData.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J/\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/storefront/mojo/SDUIMojoData;", "", ModuleResponse.JSON_PROPERTY_ELEMENT, "Lcom/expediagroup/ui/platform/mojo/protocol/model/Element;", "extractedBottomSheet", "extractedLocalStateProperties", "", "Lcom/expediagroup/ui/platform/mojo/protocol/model/StateProperty;", "<init>", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/Element;Lcom/expediagroup/ui/platform/mojo/protocol/model/Element;Ljava/util/List;)V", "getElement", "()Lcom/expediagroup/ui/platform/mojo/protocol/model/Element;", "getExtractedBottomSheet", "getExtractedLocalStateProperties", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SDUIMojoData {
    public static final int $stable = 8;

    @NotNull
    private final Element element;
    private final Element extractedBottomSheet;

    @NotNull
    private final List<StateProperty> extractedLocalStateProperties;

    /* JADX WARN: Multi-variable type inference failed */
    public SDUIMojoData(@NotNull Element element, Element element2, @NotNull List<? extends StateProperty> extractedLocalStateProperties) {
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(extractedLocalStateProperties, "extractedLocalStateProperties");
        this.element = element;
        this.extractedBottomSheet = element2;
        this.extractedLocalStateProperties = extractedLocalStateProperties;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SDUIMojoData copy$default(SDUIMojoData sDUIMojoData, Element element, Element element2, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            element = sDUIMojoData.element;
        }
        if ((i14 & 2) != 0) {
            element2 = sDUIMojoData.extractedBottomSheet;
        }
        if ((i14 & 4) != 0) {
            list = sDUIMojoData.extractedLocalStateProperties;
        }
        return sDUIMojoData.copy(element, element2, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Element getElement() {
        return this.element;
    }

    /* renamed from: component2, reason: from getter */
    public final Element getExtractedBottomSheet() {
        return this.extractedBottomSheet;
    }

    @NotNull
    public final List<StateProperty> component3() {
        return this.extractedLocalStateProperties;
    }

    @NotNull
    public final SDUIMojoData copy(@NotNull Element element, Element extractedBottomSheet, @NotNull List<? extends StateProperty> extractedLocalStateProperties) {
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(extractedLocalStateProperties, "extractedLocalStateProperties");
        return new SDUIMojoData(element, extractedBottomSheet, extractedLocalStateProperties);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIMojoData)) {
            return false;
        }
        SDUIMojoData sDUIMojoData = (SDUIMojoData) other;
        return Intrinsics.m123810e(this.element, sDUIMojoData.element) && Intrinsics.m123810e(this.extractedBottomSheet, sDUIMojoData.extractedBottomSheet) && Intrinsics.m123810e(this.extractedLocalStateProperties, sDUIMojoData.extractedLocalStateProperties);
    }

    @NotNull
    public final Element getElement() {
        return this.element;
    }

    public final Element getExtractedBottomSheet() {
        return this.extractedBottomSheet;
    }

    @NotNull
    public final List<StateProperty> getExtractedLocalStateProperties() {
        return this.extractedLocalStateProperties;
    }

    public int hashCode() {
        int iHashCode = this.element.hashCode() * 31;
        Element element = this.extractedBottomSheet;
        return ((iHashCode + (element == null ? 0 : element.hashCode())) * 31) + this.extractedLocalStateProperties.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUIMojoData(element=" + this.element + ", extractedBottomSheet=" + this.extractedBottomSheet + ", extractedLocalStateProperties=" + this.extractedLocalStateProperties + ")";
    }

    public /* synthetic */ SDUIMojoData(Element element, Element element2, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(element, (i14 & 2) != 0 ? null : element2, (i14 & 4) != 0 ? C41063f.m123527n() : list);
    }
}

package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expedia.bookings.launch.template.TemplateOrderingUseCase;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.s73;
import org.jetbrains.annotations.NotNull;

/* compiled from: MojoItem.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B]\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJj\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b \u0010\u0014J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010(\u001a\u0004\b)\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b+\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b,\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b-\u0010\u0014R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b\n\u0010\u0018R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010.\u001a\u0004\b\u000b\u0010\u0018R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010/\u001a\u0004\b0\u0010\u001bR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000e\u00101\u001a\u0004\b2\u0010\u001dR\u001a\u00104\u001a\u0002038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107¨\u00068"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/MojoItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/TemplateComponentItem;", "Lcom/expediagroup/ui/platform/mojo/protocol/model/Element;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "id", "templateComponentId", TemplateOrderingUseCase.CONFIG_PAYLOAD_ID, "", "isLoading", "isFnFVersion", "Lmd0/s73;", "lob", "shouldAddBottomPadding", "<init>", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/Element;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLmd0/s73;Ljava/lang/Boolean;)V", "component1", "()Lcom/expediagroup/ui/platform/mojo/protocol/model/Element;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()Z", "component6", "component7", "()Lmd0/s73;", "component8", "()Ljava/lang/Boolean;", "copy", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/Element;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLmd0/s73;Ljava/lang/Boolean;)Lcom/expedia/bookings/androidcommon/uilistitem/MojoItem;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/expediagroup/ui/platform/mojo/protocol/model/Element;", "getElement", "Ljava/lang/String;", "getId", "getTemplateComponentId", "getPayloadId", "Z", "Lmd0/s73;", "getLob", "Ljava/lang/Boolean;", "getShouldAddBottomPadding", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class MojoItem extends TemplateComponentItem implements StorefrontItem {
    public static final int $stable = 0;

    @NotNull
    private final BlockViewType blockViewType;
    private final Element element;

    @NotNull
    private final String id;
    private final boolean isFnFVersion;
    private final boolean isLoading;
    private final s73 lob;
    private final String payloadId;
    private final Boolean shouldAddBottomPadding;
    private final String templateComponentId;

    public /* synthetic */ MojoItem(Element element, String str, String str2, String str3, boolean z14, boolean z15, s73 s73Var, Boolean bool, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(element, (i14 & 2) != 0 ? UIListItemIds.MOJO_ITEM : str, (i14 & 4) != 0 ? null : str2, (i14 & 8) != 0 ? null : str3, z14, (i14 & 32) != 0 ? false : z15, (i14 & 64) != 0 ? null : s73Var, (i14 & 128) != 0 ? Boolean.FALSE : bool);
    }

    public static /* synthetic */ MojoItem copy$default(MojoItem mojoItem, Element element, String str, String str2, String str3, boolean z14, boolean z15, s73 s73Var, Boolean bool, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            element = mojoItem.element;
        }
        if ((i14 & 2) != 0) {
            str = mojoItem.id;
        }
        if ((i14 & 4) != 0) {
            str2 = mojoItem.templateComponentId;
        }
        if ((i14 & 8) != 0) {
            str3 = mojoItem.payloadId;
        }
        if ((i14 & 16) != 0) {
            z14 = mojoItem.isLoading;
        }
        if ((i14 & 32) != 0) {
            z15 = mojoItem.isFnFVersion;
        }
        if ((i14 & 64) != 0) {
            s73Var = mojoItem.lob;
        }
        if ((i14 & 128) != 0) {
            bool = mojoItem.shouldAddBottomPadding;
        }
        s73 s73Var2 = s73Var;
        Boolean bool2 = bool;
        boolean z16 = z14;
        boolean z17 = z15;
        return mojoItem.copy(element, str, str2, str3, z16, z17, s73Var2, bool2);
    }

    /* renamed from: component1, reason: from getter */
    public final Element getElement() {
        return this.element;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTemplateComponentId() {
        return this.templateComponentId;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPayloadId() {
        return this.payloadId;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getIsFnFVersion() {
        return this.isFnFVersion;
    }

    /* renamed from: component7, reason: from getter */
    public final s73 getLob() {
        return this.lob;
    }

    /* renamed from: component8, reason: from getter */
    public final Boolean getShouldAddBottomPadding() {
        return this.shouldAddBottomPadding;
    }

    @NotNull
    public final MojoItem copy(Element element, @NotNull String id4, String templateComponentId, String payloadId, boolean isLoading, boolean isFnFVersion, s73 lob, Boolean shouldAddBottomPadding) {
        Intrinsics.checkNotNullParameter(id4, "id");
        return new MojoItem(element, id4, templateComponentId, payloadId, isLoading, isFnFVersion, lob, shouldAddBottomPadding);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MojoItem)) {
            return false;
        }
        MojoItem mojoItem = (MojoItem) other;
        return Intrinsics.m123810e(this.element, mojoItem.element) && Intrinsics.m123810e(this.id, mojoItem.id) && Intrinsics.m123810e(this.templateComponentId, mojoItem.templateComponentId) && Intrinsics.m123810e(this.payloadId, mojoItem.payloadId) && this.isLoading == mojoItem.isLoading && this.isFnFVersion == mojoItem.isFnFVersion && this.lob == mojoItem.lob && Intrinsics.m123810e(this.shouldAddBottomPadding, mojoItem.shouldAddBottomPadding);
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public BlockViewType getBlockViewType() {
        return this.blockViewType;
    }

    public final Element getElement() {
        return this.element;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    public final s73 getLob() {
        return this.lob;
    }

    @Override // com.expedia.bookings.androidcommon.uilistitem.TemplateComponentItem
    public String getPayloadId() {
        return this.payloadId;
    }

    public final Boolean getShouldAddBottomPadding() {
        return this.shouldAddBottomPadding;
    }

    @Override // com.expedia.bookings.androidcommon.uilistitem.TemplateComponentItem
    public String getTemplateComponentId() {
        return this.templateComponentId;
    }

    public int hashCode() {
        Element element = this.element;
        int iHashCode = (((element == null ? 0 : element.hashCode()) * 31) + this.id.hashCode()) * 31;
        String str = this.templateComponentId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.payloadId;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.isLoading)) * 31) + Boolean.hashCode(this.isFnFVersion)) * 31;
        s73 s73Var = this.lob;
        int iHashCode4 = (iHashCode3 + (s73Var == null ? 0 : s73Var.hashCode())) * 31;
        Boolean bool = this.shouldAddBottomPadding;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final boolean isFnFVersion() {
        return this.isFnFVersion;
    }

    @Override // com.expedia.bookings.androidcommon.uilistitem.TemplateComponentItem
    /* renamed from: isLoading */
    public boolean getIsLoading() {
        return this.isLoading;
    }

    @NotNull
    public String toString() {
        return "MojoItem(element=" + this.element + ", id=" + this.id + ", templateComponentId=" + this.templateComponentId + ", payloadId=" + this.payloadId + ", isLoading=" + this.isLoading + ", isFnFVersion=" + this.isFnFVersion + ", lob=" + this.lob + ", shouldAddBottomPadding=" + this.shouldAddBottomPadding + ")";
    }

    public MojoItem(Element element, @NotNull String id4, String str, String str2, boolean z14, boolean z15, s73 s73Var, Boolean bool) {
        Intrinsics.checkNotNullParameter(id4, "id");
        this.element = element;
        this.id = id4;
        this.templateComponentId = str;
        this.payloadId = str2;
        this.isLoading = z14;
        this.isFnFVersion = z15;
        this.lob = s73Var;
        this.shouldAddBottomPadding = bool;
        this.blockViewType = BlockViewType.MOJO_ITEM;
    }
}

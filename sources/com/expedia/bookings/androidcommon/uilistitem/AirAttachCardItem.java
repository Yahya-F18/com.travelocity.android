package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.action.AppAction;
import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rr1.AbstractC65899b;

/* compiled from: AirAttachCardItem.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJP\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b'\u0010\u000eR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b(\u0010\u000eR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b)\u0010\u000eR\u001a\u0010+\u001a\u00020*8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/AirAttachCardItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lrr1/b;", "graphic", "Lcom/expedia/bookings/androidcommon/action/AppAction;", "action", "id", "linkText", "title", "<init>", "(Ljava/lang/String;Lrr1/b;Lcom/expedia/bookings/androidcommon/action/AppAction;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lrr1/b;", "component3", "()Lcom/expedia/bookings/androidcommon/action/AppAction;", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Lrr1/b;Lcom/expedia/bookings/androidcommon/action/AppAction;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/uilistitem/AirAttachCardItem;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "Lrr1/b;", "getGraphic", "Lcom/expedia/bookings/androidcommon/action/AppAction;", "getAction", "getId", "getLinkText", "getTitle", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AirAttachCardItem implements StorefrontItem {
    public static final int $stable = 0;

    @NotNull
    private final AppAction action;

    @NotNull
    private final BlockViewType blockViewType;

    @NotNull
    private final AbstractC65899b graphic;

    @NotNull
    private final String id;
    private final String linkText;

    @NotNull
    private final String text;
    private final String title;

    public AirAttachCardItem(@NotNull String text, @NotNull AbstractC65899b graphic, @NotNull AppAction action, @NotNull String id4, String str, String str2) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(graphic, "graphic");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(id4, "id");
        this.text = text;
        this.graphic = graphic;
        this.action = action;
        this.id = id4;
        this.linkText = str;
        this.title = str2;
        this.blockViewType = BlockViewType.AIR_ATTACH;
    }

    public static /* synthetic */ AirAttachCardItem copy$default(AirAttachCardItem airAttachCardItem, String str, AbstractC65899b abstractC65899b, AppAction appAction, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = airAttachCardItem.text;
        }
        if ((i14 & 2) != 0) {
            abstractC65899b = airAttachCardItem.graphic;
        }
        if ((i14 & 4) != 0) {
            appAction = airAttachCardItem.action;
        }
        if ((i14 & 8) != 0) {
            str2 = airAttachCardItem.id;
        }
        if ((i14 & 16) != 0) {
            str3 = airAttachCardItem.linkText;
        }
        if ((i14 & 32) != 0) {
            str4 = airAttachCardItem.title;
        }
        String str5 = str3;
        String str6 = str4;
        return airAttachCardItem.copy(str, abstractC65899b, appAction, str2, str5, str6);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final AbstractC65899b getGraphic() {
        return this.graphic;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final AppAction getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component5, reason: from getter */
    public final String getLinkText() {
        return this.linkText;
    }

    /* renamed from: component6, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final AirAttachCardItem copy(@NotNull String text, @NotNull AbstractC65899b graphic, @NotNull AppAction action, @NotNull String id4, String linkText, String title) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(graphic, "graphic");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(id4, "id");
        return new AirAttachCardItem(text, graphic, action, id4, linkText, title);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AirAttachCardItem)) {
            return false;
        }
        AirAttachCardItem airAttachCardItem = (AirAttachCardItem) other;
        return Intrinsics.m123810e(this.text, airAttachCardItem.text) && Intrinsics.m123810e(this.graphic, airAttachCardItem.graphic) && Intrinsics.m123810e(this.action, airAttachCardItem.action) && Intrinsics.m123810e(this.id, airAttachCardItem.id) && Intrinsics.m123810e(this.linkText, airAttachCardItem.linkText) && Intrinsics.m123810e(this.title, airAttachCardItem.title);
    }

    @NotNull
    public final AppAction getAction() {
        return this.action;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public BlockViewType getBlockViewType() {
        return this.blockViewType;
    }

    @NotNull
    public final AbstractC65899b getGraphic() {
        return this.graphic;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    public final String getLinkText() {
        return this.linkText;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((((((this.text.hashCode() * 31) + this.graphic.hashCode()) * 31) + this.action.hashCode()) * 31) + this.id.hashCode()) * 31;
        String str = this.linkText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AirAttachCardItem(text=" + this.text + ", graphic=" + this.graphic + ", action=" + this.action + ", id=" + this.id + ", linkText=" + this.linkText + ", title=" + this.title + ")";
    }

    public /* synthetic */ AirAttachCardItem(String str, AbstractC65899b abstractC65899b, AppAction appAction, String str2, String str3, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, abstractC65899b, appAction, (i14 & 8) != 0 ? UIListItemIds.AIR_ATTACH : str2, str3, str4);
    }
}

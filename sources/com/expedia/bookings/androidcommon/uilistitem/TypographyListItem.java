package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expedia.bookings.androidcommon.uilistitem.TextListItem;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;

/* compiled from: TextListItem.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\r¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/TypographyListItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/TextListItem;", "", "id", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd3/e;", "style", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd3/e;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lmd3/e;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lmd3/e;)Lcom/expedia/bookings/androidcommon/uilistitem/TypographyListItem;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getText", "Lmd3/e;", "getStyle", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TypographyListItem implements TextListItem {
    public static final int $stable = 0;

    @NotNull
    private final String id;

    @NotNull
    private final AbstractC52077e style;

    @NotNull
    private final String text;

    public TypographyListItem(@NotNull String id4, @NotNull String text, @NotNull AbstractC52077e style) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(style, "style");
        this.id = id4;
        this.text = text;
        this.style = style;
    }

    public static /* synthetic */ TypographyListItem copy$default(TypographyListItem typographyListItem, String str, String str2, AbstractC52077e abstractC52077e, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = typographyListItem.id;
        }
        if ((i14 & 2) != 0) {
            str2 = typographyListItem.text;
        }
        if ((i14 & 4) != 0) {
            abstractC52077e = typographyListItem.style;
        }
        return typographyListItem.copy(str, str2, abstractC52077e);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final AbstractC52077e getStyle() {
        return this.style;
    }

    @NotNull
    public final TypographyListItem copy(@NotNull String id4, @NotNull String text, @NotNull AbstractC52077e style) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(style, "style");
        return new TypographyListItem(id4, text, style);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TypographyListItem)) {
            return false;
        }
        TypographyListItem typographyListItem = (TypographyListItem) other;
        return Intrinsics.m123810e(this.id, typographyListItem.id) && Intrinsics.m123810e(this.text, typographyListItem.text) && Intrinsics.m123810e(this.style, typographyListItem.style);
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    public BlockViewType getBlockViewType() {
        return TextListItem.DefaultImpls.getBlockViewType(this);
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    @NotNull
    public final AbstractC52077e getStyle() {
        return this.style;
    }

    @Override // com.expedia.bookings.androidcommon.uilistitem.TextListItem
    @NotNull
    public String getText() {
        return this.text;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.text.hashCode()) * 31) + this.style.hashCode();
    }

    @NotNull
    public String toString() {
        return "TypographyListItem(id=" + this.id + ", text=" + this.text + ", style=" + this.style + ")";
    }
}

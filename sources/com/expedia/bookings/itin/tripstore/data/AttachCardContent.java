package com.expedia.bookings.itin.tripstore.data;

import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AttachCard.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u000bHÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0007HÆ\u0003Jn\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0005HÖ\u0001J\t\u0010.\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018¨\u0006/"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/AttachCardContent;", "", "type", "Lcom/expedia/bookings/itin/tripstore/data/AttachCardTemplateType;", "variant", "", "title", "", TextNodeElement.JSON_PROPERTY_TEXT, "iconToken", "expiry", "", "actions", "", "Lcom/expedia/bookings/itin/tripstore/data/AttachCardAction;", "linkText", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/AttachCardTemplateType;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/util/List;Ljava/lang/String;)V", "getType", "()Lcom/expedia/bookings/itin/tripstore/data/AttachCardTemplateType;", "getVariant", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTitle", "()Ljava/lang/String;", "getText", "getIconToken", "getExpiry", "()J", "getActions", "()Ljava/util/List;", "getLinkText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Lcom/expedia/bookings/itin/tripstore/data/AttachCardTemplateType;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/util/List;Ljava/lang/String;)Lcom/expedia/bookings/itin/tripstore/data/AttachCardContent;", "equals", "", "other", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class AttachCardContent {
    private final List<AttachCardAction> actions;
    private final long expiry;
    private final String iconToken;
    private final String linkText;

    @NotNull
    private final String text;

    @NotNull
    private final String title;
    private final AttachCardTemplateType type;
    private final Integer variant;

    public AttachCardContent(AttachCardTemplateType attachCardTemplateType, Integer num, @NotNull String title, @NotNull String text, String str, long j14, List<AttachCardAction> list, String str2) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        this.type = attachCardTemplateType;
        this.variant = num;
        this.title = title;
        this.text = text;
        this.iconToken = str;
        this.expiry = j14;
        this.actions = list;
        this.linkText = str2;
    }

    public static /* synthetic */ AttachCardContent copy$default(AttachCardContent attachCardContent, AttachCardTemplateType attachCardTemplateType, Integer num, String str, String str2, String str3, long j14, List list, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            attachCardTemplateType = attachCardContent.type;
        }
        if ((i14 & 2) != 0) {
            num = attachCardContent.variant;
        }
        if ((i14 & 4) != 0) {
            str = attachCardContent.title;
        }
        if ((i14 & 8) != 0) {
            str2 = attachCardContent.text;
        }
        if ((i14 & 16) != 0) {
            str3 = attachCardContent.iconToken;
        }
        if ((i14 & 32) != 0) {
            j14 = attachCardContent.expiry;
        }
        if ((i14 & 64) != 0) {
            list = attachCardContent.actions;
        }
        if ((i14 & 128) != 0) {
            str4 = attachCardContent.linkText;
        }
        long j15 = j14;
        String str5 = str2;
        String str6 = str3;
        String str7 = str;
        return attachCardContent.copy(attachCardTemplateType, num, str7, str5, str6, j15, list, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final AttachCardTemplateType getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getVariant() {
        return this.variant;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component5, reason: from getter */
    public final String getIconToken() {
        return this.iconToken;
    }

    /* renamed from: component6, reason: from getter */
    public final long getExpiry() {
        return this.expiry;
    }

    public final List<AttachCardAction> component7() {
        return this.actions;
    }

    /* renamed from: component8, reason: from getter */
    public final String getLinkText() {
        return this.linkText;
    }

    @NotNull
    public final AttachCardContent copy(AttachCardTemplateType type, Integer variant, @NotNull String title, @NotNull String text, String iconToken, long expiry, List<AttachCardAction> actions, String linkText) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        return new AttachCardContent(type, variant, title, text, iconToken, expiry, actions, linkText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttachCardContent)) {
            return false;
        }
        AttachCardContent attachCardContent = (AttachCardContent) other;
        return this.type == attachCardContent.type && Intrinsics.m123810e(this.variant, attachCardContent.variant) && Intrinsics.m123810e(this.title, attachCardContent.title) && Intrinsics.m123810e(this.text, attachCardContent.text) && Intrinsics.m123810e(this.iconToken, attachCardContent.iconToken) && this.expiry == attachCardContent.expiry && Intrinsics.m123810e(this.actions, attachCardContent.actions) && Intrinsics.m123810e(this.linkText, attachCardContent.linkText);
    }

    public final List<AttachCardAction> getActions() {
        return this.actions;
    }

    public final long getExpiry() {
        return this.expiry;
    }

    public final String getIconToken() {
        return this.iconToken;
    }

    public final String getLinkText() {
        return this.linkText;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final AttachCardTemplateType getType() {
        return this.type;
    }

    public final Integer getVariant() {
        return this.variant;
    }

    public int hashCode() {
        AttachCardTemplateType attachCardTemplateType = this.type;
        int iHashCode = (attachCardTemplateType == null ? 0 : attachCardTemplateType.hashCode()) * 31;
        Integer num = this.variant;
        int iHashCode2 = (((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.title.hashCode()) * 31) + this.text.hashCode()) * 31;
        String str = this.iconToken;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.expiry)) * 31;
        List<AttachCardAction> list = this.actions;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.linkText;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AttachCardContent(type=" + this.type + ", variant=" + this.variant + ", title=" + this.title + ", text=" + this.text + ", iconToken=" + this.iconToken + ", expiry=" + this.expiry + ", actions=" + this.actions + ", linkText=" + this.linkText + ")";
    }
}

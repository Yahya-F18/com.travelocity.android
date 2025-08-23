package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AttachCard.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/AttachCardAction;", "", "title", "", "url", "name", "type", "Lcom/expedia/bookings/itin/tripstore/data/AttachCardTemplateActionType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/AttachCardTemplateActionType;)V", "getTitle", "()Ljava/lang/String;", "getUrl", "getName", "getType", "()Lcom/expedia/bookings/itin/tripstore/data/AttachCardTemplateActionType;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class AttachCardAction {

    @NotNull
    private final String name;
    private final String title;
    private final AttachCardTemplateActionType type;

    @NotNull
    private final String url;

    public AttachCardAction(String str, @NotNull String url, @NotNull String name, AttachCardTemplateActionType attachCardTemplateActionType) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(name, "name");
        this.title = str;
        this.url = url;
        this.name = name;
        this.type = attachCardTemplateActionType;
    }

    public static /* synthetic */ AttachCardAction copy$default(AttachCardAction attachCardAction, String str, String str2, String str3, AttachCardTemplateActionType attachCardTemplateActionType, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = attachCardAction.title;
        }
        if ((i14 & 2) != 0) {
            str2 = attachCardAction.url;
        }
        if ((i14 & 4) != 0) {
            str3 = attachCardAction.name;
        }
        if ((i14 & 8) != 0) {
            attachCardTemplateActionType = attachCardAction.type;
        }
        return attachCardAction.copy(str, str2, str3, attachCardTemplateActionType);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component4, reason: from getter */
    public final AttachCardTemplateActionType getType() {
        return this.type;
    }

    @NotNull
    public final AttachCardAction copy(String title, @NotNull String url, @NotNull String name, AttachCardTemplateActionType type) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(name, "name");
        return new AttachCardAction(title, url, name, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttachCardAction)) {
            return false;
        }
        AttachCardAction attachCardAction = (AttachCardAction) other;
        return Intrinsics.m123810e(this.title, attachCardAction.title) && Intrinsics.m123810e(this.url, attachCardAction.url) && Intrinsics.m123810e(this.name, attachCardAction.name) && this.type == attachCardAction.type;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final String getTitle() {
        return this.title;
    }

    public final AttachCardTemplateActionType getType() {
        return this.type;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.url.hashCode()) * 31) + this.name.hashCode()) * 31;
        AttachCardTemplateActionType attachCardTemplateActionType = this.type;
        return iHashCode + (attachCardTemplateActionType != null ? attachCardTemplateActionType.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AttachCardAction(title=" + this.title + ", url=" + this.url + ", name=" + this.name + ", type=" + this.type + ")";
    }
}

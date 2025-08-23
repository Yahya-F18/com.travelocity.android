package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AttachCard.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/AttachCard;", "", "template", "Lcom/expedia/bookings/itin/tripstore/data/AttachCardTemplate;", "content", "Lcom/expedia/bookings/itin/tripstore/data/AttachCardContent;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/AttachCardTemplate;Lcom/expedia/bookings/itin/tripstore/data/AttachCardContent;)V", "getTemplate", "()Lcom/expedia/bookings/itin/tripstore/data/AttachCardTemplate;", "getContent", "()Lcom/expedia/bookings/itin/tripstore/data/AttachCardContent;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class AttachCard {

    @NotNull
    private final AttachCardContent content;
    private final AttachCardTemplate template;

    public AttachCard(AttachCardTemplate attachCardTemplate, @NotNull AttachCardContent content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.template = attachCardTemplate;
        this.content = content;
    }

    public static /* synthetic */ AttachCard copy$default(AttachCard attachCard, AttachCardTemplate attachCardTemplate, AttachCardContent attachCardContent, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            attachCardTemplate = attachCard.template;
        }
        if ((i14 & 2) != 0) {
            attachCardContent = attachCard.content;
        }
        return attachCard.copy(attachCardTemplate, attachCardContent);
    }

    /* renamed from: component1, reason: from getter */
    public final AttachCardTemplate getTemplate() {
        return this.template;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final AttachCardContent getContent() {
        return this.content;
    }

    @NotNull
    public final AttachCard copy(AttachCardTemplate template, @NotNull AttachCardContent content) {
        Intrinsics.checkNotNullParameter(content, "content");
        return new AttachCard(template, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttachCard)) {
            return false;
        }
        AttachCard attachCard = (AttachCard) other;
        return this.template == attachCard.template && Intrinsics.m123810e(this.content, attachCard.content);
    }

    @NotNull
    public final AttachCardContent getContent() {
        return this.content;
    }

    public final AttachCardTemplate getTemplate() {
        return this.template;
    }

    public int hashCode() {
        AttachCardTemplate attachCardTemplate = this.template;
        return ((attachCardTemplate == null ? 0 : attachCardTemplate.hashCode()) * 31) + this.content.hashCode();
    }

    @NotNull
    public String toString() {
        return "AttachCard(template=" + this.template + ", content=" + this.content + ")";
    }
}

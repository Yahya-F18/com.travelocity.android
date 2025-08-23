package com.expedia.bookings.template;

import com.expedia.bookings.data.template.Template;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TemplateEntity.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/template/TemplateEntity;", "", "uri", "", "destination", "expUserId", "template", "Lcom/expedia/bookings/data/template/Template;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/template/Template;)V", "getUri", "()Ljava/lang/String;", "getDestination", "getExpUserId", "getTemplate", "()Lcom/expedia/bookings/data/template/Template;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TemplateEntity {
    public static final int $stable = 8;

    @NotNull
    private final String destination;

    @NotNull
    private final String expUserId;
    private final Template template;

    @NotNull
    private final String uri;

    public TemplateEntity(@NotNull String uri, @NotNull String destination, @NotNull String expUserId, Template template) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(expUserId, "expUserId");
        this.uri = uri;
        this.destination = destination;
        this.expUserId = expUserId;
        this.template = template;
    }

    public static /* synthetic */ TemplateEntity copy$default(TemplateEntity templateEntity, String str, String str2, String str3, Template template, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = templateEntity.uri;
        }
        if ((i14 & 2) != 0) {
            str2 = templateEntity.destination;
        }
        if ((i14 & 4) != 0) {
            str3 = templateEntity.expUserId;
        }
        if ((i14 & 8) != 0) {
            template = templateEntity.template;
        }
        return templateEntity.copy(str, str2, str3, template);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getUri() {
        return this.uri;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getDestination() {
        return this.destination;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getExpUserId() {
        return this.expUserId;
    }

    /* renamed from: component4, reason: from getter */
    public final Template getTemplate() {
        return this.template;
    }

    @NotNull
    public final TemplateEntity copy(@NotNull String uri, @NotNull String destination, @NotNull String expUserId, Template template) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(expUserId, "expUserId");
        return new TemplateEntity(uri, destination, expUserId, template);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateEntity)) {
            return false;
        }
        TemplateEntity templateEntity = (TemplateEntity) other;
        return Intrinsics.m123810e(this.uri, templateEntity.uri) && Intrinsics.m123810e(this.destination, templateEntity.destination) && Intrinsics.m123810e(this.expUserId, templateEntity.expUserId) && Intrinsics.m123810e(this.template, templateEntity.template);
    }

    @NotNull
    public final String getDestination() {
        return this.destination;
    }

    @NotNull
    public final String getExpUserId() {
        return this.expUserId;
    }

    public final Template getTemplate() {
        return this.template;
    }

    @NotNull
    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        int iHashCode = ((((this.uri.hashCode() * 31) + this.destination.hashCode()) * 31) + this.expUserId.hashCode()) * 31;
        Template template = this.template;
        return iHashCode + (template == null ? 0 : template.hashCode());
    }

    @NotNull
    public String toString() {
        return "TemplateEntity(uri=" + this.uri + ", destination=" + this.destination + ", expUserId=" + this.expUserId + ", template=" + this.template + ")";
    }
}

package com.expedia.p125lx.infosite.activityinfo;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivityContent.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/lx/infosite/activityinfo/ActivityContent;", "", "title", "", "content", "Lcom/expedia/lx/infosite/activityinfo/Content;", "maxLines", "", "seeMoreText", "<init>", "(Ljava/lang/String;Lcom/expedia/lx/infosite/activityinfo/Content;ILjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getContent", "()Lcom/expedia/lx/infosite/activityinfo/Content;", "getMaxLines", "()I", "getSeeMoreText", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ActivityContent {
    public static final int $stable = 0;

    @NotNull
    private final Content content;
    private final int maxLines;

    @NotNull
    private final String seeMoreText;

    @NotNull
    private final String title;

    public ActivityContent(@NotNull String title, @NotNull Content content, int i14, @NotNull String seeMoreText) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(seeMoreText, "seeMoreText");
        this.title = title;
        this.content = content;
        this.maxLines = i14;
        this.seeMoreText = seeMoreText;
    }

    public static /* synthetic */ ActivityContent copy$default(ActivityContent activityContent, String str, Content content, int i14, String str2, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = activityContent.title;
        }
        if ((i15 & 2) != 0) {
            content = activityContent.content;
        }
        if ((i15 & 4) != 0) {
            i14 = activityContent.maxLines;
        }
        if ((i15 & 8) != 0) {
            str2 = activityContent.seeMoreText;
        }
        return activityContent.copy(str, content, i14, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Content getContent() {
        return this.content;
    }

    /* renamed from: component3, reason: from getter */
    public final int getMaxLines() {
        return this.maxLines;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getSeeMoreText() {
        return this.seeMoreText;
    }

    @NotNull
    public final ActivityContent copy(@NotNull String title, @NotNull Content content, int maxLines, @NotNull String seeMoreText) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(seeMoreText, "seeMoreText");
        return new ActivityContent(title, content, maxLines, seeMoreText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityContent)) {
            return false;
        }
        ActivityContent activityContent = (ActivityContent) other;
        return Intrinsics.m123810e(this.title, activityContent.title) && Intrinsics.m123810e(this.content, activityContent.content) && this.maxLines == activityContent.maxLines && Intrinsics.m123810e(this.seeMoreText, activityContent.seeMoreText);
    }

    @NotNull
    public final Content getContent() {
        return this.content;
    }

    public final int getMaxLines() {
        return this.maxLines;
    }

    @NotNull
    public final String getSeeMoreText() {
        return this.seeMoreText;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((this.title.hashCode() * 31) + this.content.hashCode()) * 31) + Integer.hashCode(this.maxLines)) * 31) + this.seeMoreText.hashCode();
    }

    @NotNull
    public String toString() {
        return "ActivityContent(title=" + this.title + ", content=" + this.content + ", maxLines=" + this.maxLines + ", seeMoreText=" + this.seeMoreText + ")";
    }
}

package com.p063eg.shareduicomponents.virtualAgent.chatbot.uploadmanager;

import com.salesforce.marketingcloud.storage.p158db.C20312i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UploadResponse.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/FileMetadata;", "", "size", "", C20312i.a.f69508k, "id", "media_url", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSize", "()Ljava/lang/String;", "getContent_type", "getId", "getMedia_url", "getName", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class FileMetadata {
    public static final int $stable = 0;

    @NotNull
    private final String content_type;

    @NotNull
    private final String id;

    @NotNull
    private final String media_url;

    @NotNull
    private final String name;

    @NotNull
    private final String size;

    public FileMetadata(@NotNull String size, @NotNull String content_type, @NotNull String id4, @NotNull String media_url, @NotNull String name) {
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(content_type, "content_type");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(media_url, "media_url");
        Intrinsics.checkNotNullParameter(name, "name");
        this.size = size;
        this.content_type = content_type;
        this.id = id4;
        this.media_url = media_url;
        this.name = name;
    }

    public static /* synthetic */ FileMetadata copy$default(FileMetadata fileMetadata, String str, String str2, String str3, String str4, String str5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = fileMetadata.size;
        }
        if ((i14 & 2) != 0) {
            str2 = fileMetadata.content_type;
        }
        if ((i14 & 4) != 0) {
            str3 = fileMetadata.id;
        }
        if ((i14 & 8) != 0) {
            str4 = fileMetadata.media_url;
        }
        if ((i14 & 16) != 0) {
            str5 = fileMetadata.name;
        }
        String str6 = str5;
        String str7 = str3;
        return fileMetadata.copy(str, str2, str7, str4, str6);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getSize() {
        return this.size;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getContent_type() {
        return this.content_type;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getMedia_url() {
        return this.media_url;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final FileMetadata copy(@NotNull String size, @NotNull String content_type, @NotNull String id4, @NotNull String media_url, @NotNull String name) {
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(content_type, "content_type");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(media_url, "media_url");
        Intrinsics.checkNotNullParameter(name, "name");
        return new FileMetadata(size, content_type, id4, media_url, name);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FileMetadata)) {
            return false;
        }
        FileMetadata fileMetadata = (FileMetadata) other;
        return Intrinsics.m123810e(this.size, fileMetadata.size) && Intrinsics.m123810e(this.content_type, fileMetadata.content_type) && Intrinsics.m123810e(this.id, fileMetadata.id) && Intrinsics.m123810e(this.media_url, fileMetadata.media_url) && Intrinsics.m123810e(this.name, fileMetadata.name);
    }

    @NotNull
    public final String getContent_type() {
        return this.content_type;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getMedia_url() {
        return this.media_url;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getSize() {
        return this.size;
    }

    public int hashCode() {
        return (((((((this.size.hashCode() * 31) + this.content_type.hashCode()) * 31) + this.id.hashCode()) * 31) + this.media_url.hashCode()) * 31) + this.name.hashCode();
    }

    @NotNull
    public String toString() {
        return "FileMetadata(size=" + this.size + ", content_type=" + this.content_type + ", id=" + this.id + ", media_url=" + this.media_url + ", name=" + this.name + ")";
    }
}

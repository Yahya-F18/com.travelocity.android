package com.facebook.share.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.share.model.ShareMedia;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShareVideo.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001d2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001e\u001fB\u0011\b\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001c\u001a\u00020\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006 "}, m122960d2 = {"Lcom/facebook/share/model/ShareVideo;", "Lcom/facebook/share/model/ShareMedia;", "Lcom/facebook/share/model/ShareVideo$a;", "builder", "<init>", "(Lcom/facebook/share/model/ShareVideo$a;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "describeContents", "()I", "out", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Landroid/net/Uri;", "e", "Landroid/net/Uri;", "b", "()Landroid/net/Uri;", "localUrl", "Lcom/facebook/share/model/ShareMedia$b;", PhoneLaunchActivity.TAG, "Lcom/facebook/share/model/ShareMedia$b;", "getMediaType", "()Lcom/facebook/share/model/ShareMedia$b;", "mediaType", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes2.dex */
public final class ShareVideo extends ShareMedia<ShareVideo, C18742a> {

    /* renamed from: e, reason: from kotlin metadata */
    public final Uri localUrl;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final ShareMedia.EnumC18729b mediaType;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<ShareVideo> CREATOR = new C18743b();

    /* compiled from: ShareVideo.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/facebook/share/model/ShareVideo$a;", "Lcom/facebook/share/model/ShareMedia$a;", "Lcom/facebook/share/model/ShareVideo;", "<init>", "()V", "Landroid/net/Uri;", "localUrl", "h", "(Landroid/net/Uri;)Lcom/facebook/share/model/ShareVideo$a;", "d", "()Lcom/facebook/share/model/ShareVideo;", "model", PhoneLaunchActivity.TAG, "(Lcom/facebook/share/model/ShareVideo;)Lcom/facebook/share/model/ShareVideo$a;", "Landroid/os/Parcel;", "parcel", "g", "(Landroid/os/Parcel;)Lcom/facebook/share/model/ShareVideo$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroid/net/Uri;", "e", "()Landroid/net/Uri;", "setLocalUrl$facebook_common_release", "(Landroid/net/Uri;)V", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.share.model.ShareVideo$a */
    public static final class C18742a extends ShareMedia.AbstractC18728a<ShareVideo, C18742a> {

        /* renamed from: c, reason: from kotlin metadata */
        public Uri localUrl;

        @NotNull
        /* renamed from: d */
        public ShareVideo m49400d() {
            return new ShareVideo(this, null);
        }

        /* renamed from: e, reason: from getter */
        public final Uri getLocalUrl() {
            return this.localUrl;
        }

        @NotNull
        /* renamed from: f */
        public C18742a m49402f(ShareVideo model) {
            return model == null ? this : m49404h(model.getLocalUrl());
        }

        @NotNull
        /* renamed from: g */
        public final C18742a m49403g(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return m49402f((ShareVideo) parcel.readParcelable(ShareVideo.class.getClassLoader()));
        }

        @NotNull
        /* renamed from: h */
        public final C18742a m49404h(Uri localUrl) {
            this.localUrl = localUrl;
            return this;
        }
    }

    /* compiled from: ShareVideo.kt */
    @Metadata(m122959d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"com/facebook/share/model/ShareVideo$b", "Landroid/os/Parcelable$Creator;", "Lcom/facebook/share/model/ShareVideo;", "Landroid/os/Parcel;", "source", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/os/Parcel;)Lcom/facebook/share/model/ShareVideo;", "", "size", "", "b", "(I)[Lcom/facebook/share/model/ShareVideo;", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.share.model.ShareVideo$b */
    public static final class C18743b implements Parcelable.Creator<ShareVideo> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ShareVideo createFromParcel(@NotNull Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new ShareVideo(source);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ShareVideo[] newArray(int size) {
            return new ShareVideo[size];
        }
    }

    public /* synthetic */ ShareVideo(C18742a c18742a, DefaultConstructorMarker defaultConstructorMarker) {
        this(c18742a);
    }

    /* renamed from: b, reason: from getter */
    public final Uri getLocalUrl() {
        return this.localUrl;
    }

    @Override // com.facebook.share.model.ShareMedia, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.share.model.ShareMedia, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel out, int flags) {
        Intrinsics.checkNotNullParameter(out, "out");
        super.writeToParcel(out, flags);
        out.writeParcelable(this.localUrl, 0);
    }

    public ShareVideo(C18742a c18742a) {
        super(c18742a);
        this.mediaType = ShareMedia.EnumC18729b.VIDEO;
        this.localUrl = c18742a.getLocalUrl();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareVideo(@NotNull Parcel parcel) {
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.mediaType = ShareMedia.EnumC18729b.VIDEO;
        this.localUrl = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
    }
}

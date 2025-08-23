package com.facebook.share.model;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.share.model.ShareMedia;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SharePhoto.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 .2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002/%B\u0011\b\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010!\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0012\u0010 R\u0019\u0010'\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010-\u001a\u00020(8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u00060"}, m122960d2 = {"Lcom/facebook/share/model/SharePhoto;", "Lcom/facebook/share/model/ShareMedia;", "Lcom/facebook/share/model/SharePhoto$a;", "builder", "<init>", "(Lcom/facebook/share/model/SharePhoto$a;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "describeContents", "()I", "out", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Landroid/graphics/Bitmap;", "e", "Landroid/graphics/Bitmap;", "b", "()Landroid/graphics/Bitmap;", "bitmap", "Landroid/net/Uri;", PhoneLaunchActivity.TAG, "Landroid/net/Uri;", "d", "()Landroid/net/Uri;", "imageUrl", "", "g", "Z", "()Z", "userGenerated", "", "h", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "caption", "Lcom/facebook/share/model/ShareMedia$b;", "i", "Lcom/facebook/share/model/ShareMedia$b;", "getMediaType", "()Lcom/facebook/share/model/ShareMedia$b;", "mediaType", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes2.dex */
public final class SharePhoto extends ShareMedia<SharePhoto, C18735a> {

    /* renamed from: e, reason: from kotlin metadata */
    public final Bitmap bitmap;

    /* renamed from: f, reason: from kotlin metadata */
    public final Uri imageUrl;

    /* renamed from: g, reason: from kotlin metadata */
    public final boolean userGenerated;

    /* renamed from: h, reason: from kotlin metadata */
    public final String caption;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final ShareMedia.EnumC18729b mediaType;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<SharePhoto> CREATOR = new C18736b();

    /* compiled from: SharePhoto.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 $2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00000\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001c\u0010\u001dR(\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u00058\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R(\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\t8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0015\u0010#\u001a\u0004\b$\u0010%R$\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b!\u0010&\u001a\u0004\b'\u0010(R(\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u00118\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+¨\u0006-"}, m122960d2 = {"Lcom/facebook/share/model/SharePhoto$a;", "Lcom/facebook/share/model/ShareMedia$a;", "Lcom/facebook/share/model/SharePhoto;", "<init>", "()V", "Landroid/graphics/Bitmap;", "bitmap", "k", "(Landroid/graphics/Bitmap;)Lcom/facebook/share/model/SharePhoto$a;", "Landroid/net/Uri;", "imageUrl", "m", "(Landroid/net/Uri;)Lcom/facebook/share/model/SharePhoto$a;", "", "userGenerated", "n", "(Z)Lcom/facebook/share/model/SharePhoto$a;", "", "caption", "l", "(Ljava/lang/String;)Lcom/facebook/share/model/SharePhoto$a;", "d", "()Lcom/facebook/share/model/SharePhoto;", "model", "i", "(Lcom/facebook/share/model/SharePhoto;)Lcom/facebook/share/model/SharePhoto$a;", "Landroid/os/Parcel;", "parcel", "j", "(Landroid/os/Parcel;)Lcom/facebook/share/model/SharePhoto$a;", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroid/graphics/Bitmap;", "e", "()Landroid/graphics/Bitmap;", "Landroid/net/Uri;", "g", "()Landroid/net/Uri;", "Z", "h", "()Z", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.share.model.SharePhoto$a */
    public static final class C18735a extends ShareMedia.AbstractC18728a<SharePhoto, C18735a> {

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: c, reason: from kotlin metadata */
        public Bitmap bitmap;

        /* renamed from: d, reason: from kotlin metadata */
        public Uri imageUrl;

        /* renamed from: e, reason: from kotlin metadata */
        public boolean userGenerated;

        /* renamed from: f, reason: from kotlin metadata */
        public String caption;

        /* compiled from: SharePhoto.kt */
        @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0000¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000e\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/facebook/share/model/SharePhoto$a$a;", "", "<init>", "()V", "Landroid/os/Parcel;", "out", "", "parcelFlags", "", "Lcom/facebook/share/model/SharePhoto;", "photos", "", "b", "(Landroid/os/Parcel;ILjava/util/List;)V", "parcel", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/os/Parcel;)Ljava/util/List;", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
        /* renamed from: com.facebook.share.model.SharePhoto$a$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            /* renamed from: a */
            public final List<SharePhoto> m49389a(@NotNull Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                List<ShareMedia<?, ?>> listM49367a = ShareMedia.AbstractC18728a.INSTANCE.m49367a(parcel);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listM49367a) {
                    if (obj instanceof SharePhoto) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }

            /* renamed from: b */
            public final void m49390b(@NotNull Parcel out, int parcelFlags, @NotNull List<SharePhoto> photos) {
                Intrinsics.checkNotNullParameter(out, "out");
                Intrinsics.checkNotNullParameter(photos, "photos");
                Object[] array = photos.toArray(new SharePhoto[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                out.writeParcelableArray((SharePhoto[]) array, parcelFlags);
            }

            public Companion() {
            }
        }

        @NotNull
        /* renamed from: d */
        public SharePhoto m49378d() {
            return new SharePhoto(this, null);
        }

        /* renamed from: e, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        /* renamed from: f, reason: from getter */
        public final String getCaption() {
            return this.caption;
        }

        /* renamed from: g, reason: from getter */
        public final Uri getImageUrl() {
            return this.imageUrl;
        }

        /* renamed from: h, reason: from getter */
        public final boolean getUserGenerated() {
            return this.userGenerated;
        }

        @NotNull
        /* renamed from: i */
        public C18735a m49383i(SharePhoto model) {
            return model == null ? this : ((C18735a) super.m49365b(model)).m49385k(model.getBitmap()).m49387m(model.getImageUrl()).m49388n(model.getUserGenerated()).m49386l(model.getCaption());
        }

        @NotNull
        /* renamed from: j */
        public final C18735a m49384j(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return m49383i((SharePhoto) parcel.readParcelable(SharePhoto.class.getClassLoader()));
        }

        @NotNull
        /* renamed from: k */
        public final C18735a m49385k(Bitmap bitmap) {
            this.bitmap = bitmap;
            return this;
        }

        @NotNull
        /* renamed from: l */
        public final C18735a m49386l(String caption) {
            this.caption = caption;
            return this;
        }

        @NotNull
        /* renamed from: m */
        public final C18735a m49387m(Uri imageUrl) {
            this.imageUrl = imageUrl;
            return this;
        }

        @NotNull
        /* renamed from: n */
        public final C18735a m49388n(boolean userGenerated) {
            this.userGenerated = userGenerated;
            return this;
        }
    }

    /* compiled from: SharePhoto.kt */
    @Metadata(m122959d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"com/facebook/share/model/SharePhoto$b", "Landroid/os/Parcelable$Creator;", "Lcom/facebook/share/model/SharePhoto;", "Landroid/os/Parcel;", "source", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/os/Parcel;)Lcom/facebook/share/model/SharePhoto;", "", "size", "", "b", "(I)[Lcom/facebook/share/model/SharePhoto;", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.share.model.SharePhoto$b */
    public static final class C18736b implements Parcelable.Creator<SharePhoto> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SharePhoto createFromParcel(@NotNull Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new SharePhoto(source);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SharePhoto[] newArray(int size) {
            return new SharePhoto[size];
        }
    }

    public /* synthetic */ SharePhoto(C18735a c18735a, DefaultConstructorMarker defaultConstructorMarker) {
        this(c18735a);
    }

    /* renamed from: b, reason: from getter */
    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    /* renamed from: c, reason: from getter */
    public final String getCaption() {
        return this.caption;
    }

    /* renamed from: d, reason: from getter */
    public final Uri getImageUrl() {
        return this.imageUrl;
    }

    @Override // com.facebook.share.model.ShareMedia, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getUserGenerated() {
        return this.userGenerated;
    }

    @Override // com.facebook.share.model.ShareMedia, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel out, int flags) {
        Intrinsics.checkNotNullParameter(out, "out");
        super.writeToParcel(out, flags);
        out.writeParcelable(this.bitmap, 0);
        out.writeParcelable(this.imageUrl, 0);
        out.writeByte(this.userGenerated ? (byte) 1 : (byte) 0);
        out.writeString(this.caption);
    }

    public SharePhoto(C18735a c18735a) {
        super(c18735a);
        this.mediaType = ShareMedia.EnumC18729b.PHOTO;
        this.bitmap = c18735a.getBitmap();
        this.imageUrl = c18735a.getImageUrl();
        this.userGenerated = c18735a.getUserGenerated();
        this.caption = c18735a.getCaption();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharePhoto(@NotNull Parcel parcel) {
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.mediaType = ShareMedia.EnumC18729b.PHOTO;
        this.bitmap = (Bitmap) parcel.readParcelable(Bitmap.class.getClassLoader());
        this.imageUrl = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.userGenerated = parcel.readByte() != 0;
        this.caption = parcel.readString();
    }
}

package com.expedia.bookings.androidcommon.bitmaps;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.bitmaps.PicassoHelper;
import com.expediagroup.egds.components.core.composables.C18410b1;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import ke.HttpURI;
import ke.Uri;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import pd3.EnumC59952a;
import qc3.EnumC62199a;

/* compiled from: VideoGalleryMedia.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÂ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÂ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÂ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\bHÂ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\nHÂ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÂ\u0003¢\u0006\u0004\b\u001c\u0010\u0015J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÂ\u0003¢\u0006\u0004\b\u001d\u0010\u0015J\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010\u0019J+\u0010)\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J3\u0010)\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010.J!\u0010/\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020#2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u001f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b1\u0010!J\u000f\u00102\u001a\u00020\bH\u0016¢\u0006\u0004\b2\u0010\u0019J\u0011\u00103\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b3\u0010\u0015J\u0015\u00105\u001a\b\u0012\u0004\u0012\u00020\u001f04H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\bH\u0016¢\u0006\u0004\b7\u0010\u0019J\u0012\u00108\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b8\u00109Jr\u0010:\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b:\u0010;J\u0010\u0010<\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b<\u0010\u0015J\u0010\u0010=\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b=\u0010\u0017J\u001a\u0010@\u001a\u00020\b2\b\u0010?\u001a\u0004\u0018\u00010>HÖ\u0003¢\u0006\u0004\b@\u0010AR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010BR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010CR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010DR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010ER\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010FR\u0016\u0010\f\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010CR\u0016\u0010\r\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010CR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010G\u001a\u0004\bH\u00109R\u0016\u0010\u001e\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010E¨\u0006I"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/bitmaps/VideoGalleryMedia;", "Lcom/expedia/bookings/androidcommon/bitmaps/VideoMedia;", "", "", "imageURLs", "imageCaption", "", "placeholderId", "", "isPlaceholder", "Lke/p4;", "videoUri", "thumbnailURL", "videoDescription", "Landroid/view/View$OnTouchListener;", "ytTouchListener", "<init>", "(Ljava/util/List;Ljava/lang/String;IZLke/p4;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnTouchListener;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "()I", "component4", "()Z", "component5", "()Lke/p4;", "component6", "component7", "cacheEnabled", "", "setCacheEnabled", "(Z)V", "getCacheEnabled", "Landroid/widget/ImageView;", "imageView", "Lcom/expedia/bookings/androidcommon/bitmaps/PicassoTarget;", "target", "Landroid/graphics/drawable/Drawable;", "defaultDrawable", "loadImage", "(Landroid/widget/ImageView;Lcom/expedia/bookings/androidcommon/bitmaps/PicassoTarget;Landroid/graphics/drawable/Drawable;)V", "Landroid/content/Context;", "context", OTUXParamsKeys.OT_UX_WIDTH, "(Landroid/content/Context;ILcom/expedia/bookings/androidcommon/bitmaps/PicassoTarget;Landroid/graphics/drawable/Drawable;)V", "loadImageAndFit", "(Landroid/widget/ImageView;Landroid/graphics/drawable/Drawable;)V", "setIsPlaceholder", "getIsPlaceHolder", "getDescription", "Lkotlin/Function0;", "loadVideo", "()Lkotlin/jvm/functions/Function2;", "isVideo", "component8", "()Landroid/view/View$OnTouchListener;", "copy", "(Ljava/util/List;Ljava/lang/String;IZLke/p4;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnTouchListener;)Lcom/expedia/bookings/androidcommon/bitmaps/VideoGalleryMedia;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "Ljava/lang/String;", "I", "Z", "Lke/p4;", "Landroid/view/View$OnTouchListener;", "getYtTouchListener", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class VideoGalleryMedia implements VideoMedia {
    public static final int $stable = 8;
    private boolean cacheEnabled;
    private final String imageCaption;
    private final List<String> imageURLs;
    private boolean isPlaceholder;
    private final int placeholderId;
    private final String thumbnailURL;
    private final String videoDescription;
    private final Uri videoUri;
    private final View.OnTouchListener ytTouchListener;

    public VideoGalleryMedia(List<String> list, String str, int i14, boolean z14, Uri uri, String str2, String str3, View.OnTouchListener onTouchListener) {
        this.imageURLs = list;
        this.imageCaption = str;
        this.placeholderId = i14;
        this.isPlaceholder = z14;
        this.videoUri = uri;
        this.thumbnailURL = str2;
        this.videoDescription = str3;
        this.ytTouchListener = onTouchListener;
    }

    private final List<String> component1() {
        return this.imageURLs;
    }

    /* renamed from: component2, reason: from getter */
    private final String getImageCaption() {
        return this.imageCaption;
    }

    /* renamed from: component3, reason: from getter */
    private final int getPlaceholderId() {
        return this.placeholderId;
    }

    /* renamed from: component4, reason: from getter */
    private final boolean getIsPlaceholder() {
        return this.isPlaceholder;
    }

    /* renamed from: component5, reason: from getter */
    private final Uri getVideoUri() {
        return this.videoUri;
    }

    /* renamed from: component6, reason: from getter */
    private final String getThumbnailURL() {
        return this.thumbnailURL;
    }

    /* renamed from: component7, reason: from getter */
    private final String getVideoDescription() {
        return this.videoDescription;
    }

    public static /* synthetic */ VideoGalleryMedia copy$default(VideoGalleryMedia videoGalleryMedia, List list, String str, int i14, boolean z14, Uri uri, String str2, String str3, View.OnTouchListener onTouchListener, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            list = videoGalleryMedia.imageURLs;
        }
        if ((i15 & 2) != 0) {
            str = videoGalleryMedia.imageCaption;
        }
        if ((i15 & 4) != 0) {
            i14 = videoGalleryMedia.placeholderId;
        }
        if ((i15 & 8) != 0) {
            z14 = videoGalleryMedia.isPlaceholder;
        }
        if ((i15 & 16) != 0) {
            uri = videoGalleryMedia.videoUri;
        }
        if ((i15 & 32) != 0) {
            str2 = videoGalleryMedia.thumbnailURL;
        }
        if ((i15 & 64) != 0) {
            str3 = videoGalleryMedia.videoDescription;
        }
        if ((i15 & 128) != 0) {
            onTouchListener = videoGalleryMedia.ytTouchListener;
        }
        String str4 = str3;
        View.OnTouchListener onTouchListener2 = onTouchListener;
        Uri uri2 = uri;
        String str5 = str2;
        return videoGalleryMedia.copy(list, str, i14, z14, uri2, str5, str4, onTouchListener2);
    }

    /* renamed from: component8, reason: from getter */
    public final View.OnTouchListener getYtTouchListener() {
        return this.ytTouchListener;
    }

    @NotNull
    public final VideoGalleryMedia copy(List<String> imageURLs, String imageCaption, int placeholderId, boolean isPlaceholder, Uri videoUri, String thumbnailURL, String videoDescription, View.OnTouchListener ytTouchListener) {
        return new VideoGalleryMedia(imageURLs, imageCaption, placeholderId, isPlaceholder, videoUri, thumbnailURL, videoDescription, ytTouchListener);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoGalleryMedia)) {
            return false;
        }
        VideoGalleryMedia videoGalleryMedia = (VideoGalleryMedia) other;
        return Intrinsics.m123810e(this.imageURLs, videoGalleryMedia.imageURLs) && Intrinsics.m123810e(this.imageCaption, videoGalleryMedia.imageCaption) && this.placeholderId == videoGalleryMedia.placeholderId && this.isPlaceholder == videoGalleryMedia.isPlaceholder && Intrinsics.m123810e(this.videoUri, videoGalleryMedia.videoUri) && Intrinsics.m123810e(this.thumbnailURL, videoGalleryMedia.thumbnailURL) && Intrinsics.m123810e(this.videoDescription, videoGalleryMedia.videoDescription) && Intrinsics.m123810e(this.ytTouchListener, videoGalleryMedia.ytTouchListener);
    }

    @Override // com.expedia.bookings.androidcommon.bitmaps.IMedia
    public boolean getCacheEnabled() {
        return this.cacheEnabled;
    }

    @Override // com.expedia.bookings.androidcommon.bitmaps.IMedia
    public String getDescription() {
        return this.imageCaption;
    }

    @Override // com.expedia.bookings.androidcommon.bitmaps.IMedia
    public boolean getIsPlaceHolder() {
        return this.isPlaceholder;
    }

    public final View.OnTouchListener getYtTouchListener() {
        return this.ytTouchListener;
    }

    public int hashCode() {
        List<String> list = this.imageURLs;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.imageCaption;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.placeholderId)) * 31) + Boolean.hashCode(this.isPlaceholder)) * 31;
        Uri uri = this.videoUri;
        int iHashCode3 = (iHashCode2 + (uri == null ? 0 : uri.hashCode())) * 31;
        String str2 = this.thumbnailURL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.videoDescription;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        View.OnTouchListener onTouchListener = this.ytTouchListener;
        return iHashCode5 + (onTouchListener != null ? onTouchListener.hashCode() : 0);
    }

    @Override // com.expedia.bookings.androidcommon.bitmaps.VideoMedia
    public boolean isVideo() {
        return this.videoUri != null;
    }

    @Override // com.expedia.bookings.androidcommon.bitmaps.IMedia
    public void loadImage(@NotNull ImageView imageView, PicassoTarget target, Drawable defaultDrawable) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        imageView.setContentDescription(this.imageCaption);
        new PicassoHelper.Builder(imageView).setPlaceholder(defaultDrawable).setCacheEnabled(this.cacheEnabled).setTarget(target).setError(this.placeholderId).build().load(this.imageURLs);
    }

    @Override // com.expedia.bookings.androidcommon.bitmaps.IMedia
    public void loadImageAndFit(@NotNull ImageView imageView, Drawable defaultDrawable) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        imageView.setContentDescription(this.imageCaption);
        new PicassoHelper.Builder(imageView).setPlaceholder(defaultDrawable).setCacheEnabled(this.cacheEnabled).setError(this.placeholderId).fit().centerCrop().build().load(this.imageURLs);
    }

    @Override // com.expedia.bookings.androidcommon.bitmaps.VideoMedia
    @NotNull
    public Function2<InterfaceC3048a, Integer, Unit> loadVideo() {
        HttpURI httpURI;
        Uri uri = this.videoUri;
        final String value = (uri == null || (httpURI = uri.getHttpURI()) == null) ? null : httpURI.getValue();
        return C76975c.m241306c(208869558, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.bitmaps.VideoGalleryMedia.loadVideo.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(208869558, i14, -1, "com.expedia.bookings.androidcommon.bitmaps.VideoGalleryMedia.loadVideo.<anonymous> (VideoGalleryMedia.kt:95)");
                }
                if (value != null) {
                    EnumC59952a enumC59952a = EnumC59952a.f238313f;
                    String str = this.thumbnailURL;
                    if (str == null) {
                        str = "";
                    }
                    EnumC62199a enumC62199a = EnumC62199a.f247569f;
                    View.OnTouchListener ytTouchListener = this.getYtTouchListener();
                    Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "EGDSVideo test");
                    C18410b1.m45756i(value, enumC59952a, modifierM15206a, str, enumC62199a, true, null, ytTouchListener, true, true, interfaceC3048a, 906191280, 64);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        });
    }

    @Override // com.expedia.bookings.androidcommon.bitmaps.IMedia
    public void setCacheEnabled(boolean cacheEnabled) {
        this.cacheEnabled = cacheEnabled;
    }

    @Override // com.expedia.bookings.androidcommon.bitmaps.IMedia
    public void setIsPlaceholder(boolean isPlaceholder) {
        this.isPlaceholder = isPlaceholder;
    }

    @NotNull
    public String toString() {
        return "VideoGalleryMedia(imageURLs=" + this.imageURLs + ", imageCaption=" + this.imageCaption + ", placeholderId=" + this.placeholderId + ", isPlaceholder=" + this.isPlaceholder + ", videoUri=" + this.videoUri + ", thumbnailURL=" + this.thumbnailURL + ", videoDescription=" + this.videoDescription + ", ytTouchListener=" + this.ytTouchListener + ")";
    }

    @Override // com.expedia.bookings.androidcommon.bitmaps.IMedia
    public void loadImage(@NotNull Context context, int width, PicassoTarget target, Drawable defaultDrawable) {
        Intrinsics.checkNotNullParameter(context, "context");
        PicassoHelper.Builder error = new PicassoHelper.Builder(context).setPlaceholder(defaultDrawable).setCacheEnabled(this.cacheEnabled).setError(this.placeholderId);
        if (target != null) {
            error.setTarget(target);
        } else {
            error.fit();
        }
        error.build().load(this.imageURLs);
    }

    public /* synthetic */ VideoGalleryMedia(List list, String str, int i14, boolean z14, Uri uri, String str2, String str3, View.OnTouchListener onTouchListener, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str, (i15 & 4) != 0 ? 0 : i14, (i15 & 8) != 0 ? false : z14, uri, str2, str3, (i15 & 128) != 0 ? null : onTouchListener);
    }
}

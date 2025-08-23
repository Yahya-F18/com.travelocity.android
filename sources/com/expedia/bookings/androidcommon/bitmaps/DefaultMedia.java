package com.expedia.bookings.androidcommon.bitmaps;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.expedia.bookings.androidcommon.bitmaps.PicassoHelper;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DefaultMedia.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B7\b\u0007\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u001a\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J.\u0010\r\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\tH\u0016J\b\u0010\u001a\u001a\u00020\tH\u0016J\u0010\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\u001c\u001a\u00020\tH\u0016J\n\u0010\u001d\u001a\u0004\u0018\u00010\u0004H\u0016J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÂ\u0003J\t\u0010 \u001a\u00020\u0007HÂ\u0003J\t\u0010!\u001a\u00020\tHÂ\u0003J;\u0010\"\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010#\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\u0007HÖ\u0001J\t\u0010'\u001a\u00020\u0004HÖ\u0001R\u0016\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/bitmaps/DefaultMedia;", "Lcom/expedia/bookings/androidcommon/bitmaps/IMedia;", "imageURLs", "", "", "imageCaption", "placeholderId", "", "isPlaceholder", "", "<init>", "(Ljava/util/List;Ljava/lang/String;IZ)V", "cacheEnabled", "loadImage", "", "imageView", "Landroid/widget/ImageView;", "target", "Lcom/expedia/bookings/androidcommon/bitmaps/PicassoTarget;", "defaultDrawable", "Landroid/graphics/drawable/Drawable;", "loadImageAndFit", "context", "Landroid/content/Context;", OTUXParamsKeys.OT_UX_WIDTH, "setCacheEnabled", "getCacheEnabled", "setIsPlaceholder", "getIsPlaceHolder", "getDescription", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class DefaultMedia implements IMedia {
    public static final int $stable = 8;
    private boolean cacheEnabled;
    private final String imageCaption;
    private final List<String> imageURLs;
    private boolean isPlaceholder;
    private int placeholderId;

    @JvmOverloads
    public DefaultMedia(List<String> list, String str) {
        this(list, str, 0, false, 12, null);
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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DefaultMedia copy$default(DefaultMedia defaultMedia, List list, String str, int i14, boolean z14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            list = defaultMedia.imageURLs;
        }
        if ((i15 & 2) != 0) {
            str = defaultMedia.imageCaption;
        }
        if ((i15 & 4) != 0) {
            i14 = defaultMedia.placeholderId;
        }
        if ((i15 & 8) != 0) {
            z14 = defaultMedia.isPlaceholder;
        }
        return defaultMedia.copy(list, str, i14, z14);
    }

    @NotNull
    public final DefaultMedia copy(List<String> imageURLs, String imageCaption, int placeholderId, boolean isPlaceholder) {
        return new DefaultMedia(imageURLs, imageCaption, placeholderId, isPlaceholder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DefaultMedia)) {
            return false;
        }
        DefaultMedia defaultMedia = (DefaultMedia) other;
        return Intrinsics.m123810e(this.imageURLs, defaultMedia.imageURLs) && Intrinsics.m123810e(this.imageCaption, defaultMedia.imageCaption) && this.placeholderId == defaultMedia.placeholderId && this.isPlaceholder == defaultMedia.isPlaceholder;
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

    public int hashCode() {
        List<String> list = this.imageURLs;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.imageCaption;
        return ((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Integer.hashCode(this.placeholderId)) * 31) + Boolean.hashCode(this.isPlaceholder);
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
        return "DefaultMedia(imageURLs=" + this.imageURLs + ", imageCaption=" + this.imageCaption + ", placeholderId=" + this.placeholderId + ", isPlaceholder=" + this.isPlaceholder + ")";
    }

    @JvmOverloads
    public DefaultMedia(List<String> list, String str, int i14) {
        this(list, str, i14, false, 8, null);
    }

    @JvmOverloads
    public DefaultMedia(List<String> list, String str, int i14, boolean z14) {
        this.imageURLs = list;
        this.imageCaption = str;
        this.placeholderId = i14;
        this.isPlaceholder = z14;
    }

    public /* synthetic */ DefaultMedia(List list, String str, int i14, boolean z14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str, (i15 & 4) != 0 ? 0 : i14, (i15 & 8) != 0 ? false : z14);
    }

    @Override // com.expedia.bookings.androidcommon.bitmaps.IMedia
    public void loadImage(Context context, int width, PicassoTarget target, Drawable defaultDrawable) {
        new PicassoHelper.Builder(context).setPlaceholder(defaultDrawable).setCacheEnabled(this.cacheEnabled).setError(this.placeholderId).fit().centerCrop().build().load(this.imageURLs);
    }
}

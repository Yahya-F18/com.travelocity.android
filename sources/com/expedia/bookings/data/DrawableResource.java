package com.expedia.bookings.data;

import android.graphics.drawable.Drawable;
import com.expedia.cars.utils.CarConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DrawableResource.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/data/DrawableResource;", "", "contentDescription", "", "<init>", "(Ljava/lang/String;)V", "getContentDescription", "()Ljava/lang/String;", "UrlHolder", "ResIdHolder", "DrawableHolder", "Lcom/expedia/bookings/data/DrawableResource$DrawableHolder;", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "Lcom/expedia/bookings/data/DrawableResource$UrlHolder;", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class DrawableResource {
    private final String contentDescription;

    /* compiled from: DrawableResource.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/data/DrawableResource$DrawableHolder;", "Lcom/expedia/bookings/data/DrawableResource;", CarConstants.KEY_DRAWABLE, "Landroid/graphics/drawable/Drawable;", "contentDescription", "", "<init>", "(Landroid/graphics/drawable/Drawable;Ljava/lang/String;)V", "getDrawable", "()Landroid/graphics/drawable/Drawable;", "getContentDescription", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class DrawableHolder extends DrawableResource {
        private final String contentDescription;

        @NotNull
        private final Drawable drawable;

        public /* synthetic */ DrawableHolder(Drawable drawable, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(drawable, (i14 & 2) != 0 ? null : str);
        }

        public static /* synthetic */ DrawableHolder copy$default(DrawableHolder drawableHolder, Drawable drawable, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                drawable = drawableHolder.drawable;
            }
            if ((i14 & 2) != 0) {
                str = drawableHolder.contentDescription;
            }
            return drawableHolder.copy(drawable, str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Drawable getDrawable() {
            return this.drawable;
        }

        /* renamed from: component2, reason: from getter */
        public final String getContentDescription() {
            return this.contentDescription;
        }

        @NotNull
        public final DrawableHolder copy(@NotNull Drawable drawable, String contentDescription) {
            Intrinsics.checkNotNullParameter(drawable, "drawable");
            return new DrawableHolder(drawable, contentDescription);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DrawableHolder)) {
                return false;
            }
            DrawableHolder drawableHolder = (DrawableHolder) other;
            return Intrinsics.m123810e(this.drawable, drawableHolder.drawable) && Intrinsics.m123810e(this.contentDescription, drawableHolder.contentDescription);
        }

        @Override // com.expedia.bookings.data.DrawableResource
        public String getContentDescription() {
            return this.contentDescription;
        }

        @NotNull
        public final Drawable getDrawable() {
            return this.drawable;
        }

        public int hashCode() {
            int iHashCode = this.drawable.hashCode() * 31;
            String str = this.contentDescription;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "DrawableHolder(drawable=" + this.drawable + ", contentDescription=" + this.contentDescription + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DrawableHolder(@NotNull Drawable drawable, String str) {
            super(str, null);
            Intrinsics.checkNotNullParameter(drawable, "drawable");
            this.drawable = drawable;
            this.contentDescription = str;
        }
    }

    /* compiled from: DrawableResource.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "Lcom/expedia/bookings/data/DrawableResource;", "id", "", "contentDescription", "", "centerInside", "", "<init>", "(ILjava/lang/String;Z)V", "getId", "()I", "getContentDescription", "()Ljava/lang/String;", "getCenterInside", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ResIdHolder extends DrawableResource {
        private final boolean centerInside;
        private final String contentDescription;
        private final int id;

        public /* synthetic */ ResIdHolder(int i14, String str, boolean z14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this(i14, (i15 & 2) != 0 ? null : str, (i15 & 4) != 0 ? false : z14);
        }

        public static /* synthetic */ ResIdHolder copy$default(ResIdHolder resIdHolder, int i14, String str, boolean z14, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                i14 = resIdHolder.id;
            }
            if ((i15 & 2) != 0) {
                str = resIdHolder.contentDescription;
            }
            if ((i15 & 4) != 0) {
                z14 = resIdHolder.centerInside;
            }
            return resIdHolder.copy(i14, str, z14);
        }

        /* renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final String getContentDescription() {
            return this.contentDescription;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getCenterInside() {
            return this.centerInside;
        }

        @NotNull
        public final ResIdHolder copy(int id4, String contentDescription, boolean centerInside) {
            return new ResIdHolder(id4, contentDescription, centerInside);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResIdHolder)) {
                return false;
            }
            ResIdHolder resIdHolder = (ResIdHolder) other;
            return this.id == resIdHolder.id && Intrinsics.m123810e(this.contentDescription, resIdHolder.contentDescription) && this.centerInside == resIdHolder.centerInside;
        }

        public final boolean getCenterInside() {
            return this.centerInside;
        }

        @Override // com.expedia.bookings.data.DrawableResource
        public String getContentDescription() {
            return this.contentDescription;
        }

        public final int getId() {
            return this.id;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.id) * 31;
            String str = this.contentDescription;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.centerInside);
        }

        @NotNull
        public String toString() {
            return "ResIdHolder(id=" + this.id + ", contentDescription=" + this.contentDescription + ", centerInside=" + this.centerInside + ")";
        }

        public ResIdHolder(int i14, String str, boolean z14) {
            super(str, null);
            this.id = i14;
            this.contentDescription = str;
            this.centerInside = z14;
        }
    }

    /* compiled from: DrawableResource.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/data/DrawableResource$UrlHolder;", "Lcom/expedia/bookings/data/DrawableResource;", "url", "", "contentDescription", "centerInside", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getUrl", "()Ljava/lang/String;", "getContentDescription", "getCenterInside", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class UrlHolder extends DrawableResource {
        private final boolean centerInside;
        private final String contentDescription;

        @NotNull
        private final String url;

        public /* synthetic */ UrlHolder(String str, String str2, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i14 & 4) != 0 ? false : z14);
        }

        public static /* synthetic */ UrlHolder copy$default(UrlHolder urlHolder, String str, String str2, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = urlHolder.url;
            }
            if ((i14 & 2) != 0) {
                str2 = urlHolder.contentDescription;
            }
            if ((i14 & 4) != 0) {
                z14 = urlHolder.centerInside;
            }
            return urlHolder.copy(str, str2, z14);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* renamed from: component2, reason: from getter */
        public final String getContentDescription() {
            return this.contentDescription;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getCenterInside() {
            return this.centerInside;
        }

        @NotNull
        public final UrlHolder copy(@NotNull String url, String contentDescription, boolean centerInside) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new UrlHolder(url, contentDescription, centerInside);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UrlHolder)) {
                return false;
            }
            UrlHolder urlHolder = (UrlHolder) other;
            return Intrinsics.m123810e(this.url, urlHolder.url) && Intrinsics.m123810e(this.contentDescription, urlHolder.contentDescription) && this.centerInside == urlHolder.centerInside;
        }

        public final boolean getCenterInside() {
            return this.centerInside;
        }

        @Override // com.expedia.bookings.data.DrawableResource
        public String getContentDescription() {
            return this.contentDescription;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            int iHashCode = this.url.hashCode() * 31;
            String str = this.contentDescription;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.centerInside);
        }

        @NotNull
        public String toString() {
            return "UrlHolder(url=" + this.url + ", contentDescription=" + this.contentDescription + ", centerInside=" + this.centerInside + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UrlHolder(@NotNull String url, String str, boolean z14) {
            super(str, null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.contentDescription = str;
            this.centerInside = z14;
        }
    }

    public /* synthetic */ DrawableResource(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public String getContentDescription() {
        return this.contentDescription;
    }

    private DrawableResource(String str) {
        this.contentDescription = str;
    }
}
